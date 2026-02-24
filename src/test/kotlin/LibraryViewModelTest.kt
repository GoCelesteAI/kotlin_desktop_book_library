import kotlinx.coroutines.test.runTest
import kotlin.test.*

class FakeBookRepository : BookRepository {
    private val books = listOf(
        Book(1, "Alpha Book", "Author A", Genre.Fiction, 2020, 4.5, "Description of Alpha"),
        Book(2, "Beta Book", "Author B", Genre.ScienceFiction, 2021, 4.0, "Description of Beta"),
        Book(3, "Gamma Story", "Author A", Genre.Mystery, 2022, 3.8, "Description of Gamma"),
    )

    override fun getAllBooks(): List<Book> = books
    override fun getBookById(id: Int): Book? = books.find { it.id == id }
    override fun searchBooks(query: String): List<Book> {
        if (query.isBlank()) return books
        val lower = query.lowercase()
        return books.filter {
            it.title.lowercase().contains(lower) || it.author.lowercase().contains(lower)
        }
    }
}

class LibraryViewModelTest {
    private fun createViewModel() = LibraryViewModel(FakeBookRepository())

    @Test
    fun `init loads all books`() = runTest {
        val vm = createViewModel()
        // Give time for init coroutine
        kotlinx.coroutines.delay(100)
        val state = vm.state.value
        assertEquals(3, state.books.size)
    }

    @Test
    fun `search filters by title`() = runTest {
        val vm = createViewModel()
        kotlinx.coroutines.delay(100)
        vm.onSearchQueryChanged("alpha")
        val state = vm.state.value
        assertEquals(1, state.books.size)
        assertEquals("Alpha Book", state.books[0].title)
    }

    @Test
    fun `search filters by author`() = runTest {
        val vm = createViewModel()
        kotlinx.coroutines.delay(100)
        vm.onSearchQueryChanged("author a")
        val state = vm.state.value
        assertEquals(2, state.books.size)
    }

    @Test
    fun `empty search returns all books`() = runTest {
        val vm = createViewModel()
        kotlinx.coroutines.delay(100)
        vm.onSearchQueryChanged("alpha")
        vm.onSearchQueryChanged("")
        val state = vm.state.value
        assertEquals(3, state.books.size)
    }

    @Test
    fun `toggleFavorite adds and removes`() = runTest {
        val vm = createViewModel()
        kotlinx.coroutines.delay(100)
        vm.toggleFavorite(1)
        assertTrue(1 in vm.state.value.favoriteIds)
        vm.toggleFavorite(1)
        assertFalse(1 in vm.state.value.favoriteIds)
    }

    @Test
    fun `toggleShowFavoritesOnly flips flag`() = runTest {
        val vm = createViewModel()
        kotlinx.coroutines.delay(100)
        assertFalse(vm.state.value.showFavoritesOnly)
        vm.toggleShowFavoritesOnly()
        assertTrue(vm.state.value.showFavoritesOnly)
        vm.toggleShowFavoritesOnly()
        assertFalse(vm.state.value.showFavoritesOnly)
    }

    @Test
    fun `selectBook sets and clears selectedBookId`() = runTest {
        val vm = createViewModel()
        kotlinx.coroutines.delay(100)
        vm.selectBook(2)
        assertEquals(2, vm.state.value.selectedBookId)
        vm.selectBook(null)
        assertNull(vm.state.value.selectedBookId)
    }
}
