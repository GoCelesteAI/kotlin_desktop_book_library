import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LibraryViewModel(private val repository: BookRepository) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _state = MutableStateFlow(LibraryUiState())
    val state: StateFlow<LibraryUiState> = _state.asStateFlow()

    init {
        scope.launch {
            _state.update { it.copy(books = repository.getAllBooks()) }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _state.update { current ->
            current.copy(
                searchQuery = query,
                books = repository.searchBooks(query),
            )
        }
    }

    fun toggleFavorite(bookId: Int) {
        _state.update { current ->
            val newFavorites = if (bookId in current.favoriteIds) {
                current.favoriteIds - bookId
            } else {
                current.favoriteIds + bookId
            }
            current.copy(favoriteIds = newFavorites)
        }
    }

    fun toggleShowFavoritesOnly() {
        _state.update { it.copy(showFavoritesOnly = !it.showFavoritesOnly) }
    }

    fun selectBook(bookId: Int?) {
        _state.update { it.copy(selectedBookId = bookId) }
    }
}
