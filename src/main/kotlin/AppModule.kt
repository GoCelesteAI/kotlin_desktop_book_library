import org.koin.dsl.module

val dataModule = module {
    single<BookRepository> { InMemoryBookRepository() }
}

val uiModule = module {
    single { LibraryViewModel(get()) }
}
