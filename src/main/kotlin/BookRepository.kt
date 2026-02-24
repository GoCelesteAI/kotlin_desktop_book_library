interface BookRepository {
    fun getAllBooks(): List<Book>
    fun getBookById(id: Int): Book?
    fun searchBooks(query: String): List<Book>
}

class InMemoryBookRepository : BookRepository {
    private val books = sampleBooks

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
