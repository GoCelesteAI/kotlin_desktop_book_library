import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import org.koin.compose.koinInject

@Composable
fun AppContent(viewModel: LibraryViewModel = koinInject()) {
    val state by viewModel.state.collectAsState()

    val displayedBooks = remember(state.books, state.favoriteIds, state.showFavoritesOnly) {
        if (state.showFavoritesOnly) {
            state.books.filter { it.id in state.favoriteIds }
        } else {
            state.books
        }
    }

    val selectedBook = remember(state.selectedBookId, state.books) {
        state.selectedBookId?.let { id -> state.books.find { it.id == id } }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Row(modifier = Modifier.fillMaxSize()) {
            BookList(
                books = displayedBooks,
                searchQuery = state.searchQuery,
                favoriteIds = state.favoriteIds,
                showFavoritesOnly = state.showFavoritesOnly,
                selectedBookId = state.selectedBookId,
                onSearchQueryChanged = viewModel::onSearchQueryChanged,
                onToggleFavorite = viewModel::toggleFavorite,
                onToggleShowFavoritesOnly = viewModel::toggleShowFavoritesOnly,
                onSelectBook = viewModel::selectBook,
                modifier = Modifier.weight(0.55f),
            )

            if (selectedBook != null) {
                BookDetail(
                    book = selectedBook!!,
                    isFavorite = selectedBook!!.id in state.favoriteIds,
                    onToggleFavorite = { viewModel.toggleFavorite(selectedBook!!.id) },
                    onClose = { viewModel.selectBook(null) },
                    modifier = Modifier.weight(0.45f),
                )
            }
        }
    }
}
