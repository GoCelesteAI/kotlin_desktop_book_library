# Book Library — Dependency Injection with Koin (Kotlin Desktop Lesson 16)

A Kotlin Compose Desktop book library app demonstrating dependency injection with Koin. Browse 18 books across 8 genres, search by title or author, favorite books, and view details in a split-panel layout.

## Features

- 18 hardcoded books across 8 genres (Fiction, Sci-Fi, Fantasy, Mystery, Romance, Non-Fiction, Horror, Historical)
- Real-time search by title or author
- Favorite books with toggle filter
- Detail panel with book info (55/45 split layout)
- Koin DI wires Repository → ViewModel → Composables
- 7 ViewModel tests with FakeBookRepository

## Source Files

| File | Description |
|------|-------------|
| `BookModels.kt` | Genre enum, Book data class, 18 sample books, LibraryUiState |
| `BookRepository.kt` | BookRepository interface + InMemoryBookRepository |
| `LibraryViewModel.kt` | StateFlow-based ViewModel with search, favorites, selection |
| `AppModule.kt` | Koin modules: dataModule + uiModule |
| `BookItem.kt` | Card composable for each book in the list |
| `BookDetail.kt` | Right panel with book details and favorite button |
| `BookList.kt` | Left panel with search, filter, and LazyColumn |
| `AppContent.kt` | Root composable using koinInject for ViewModel |
| `Main.kt` | KoinApplication wrapper with dark Material theme |
| `LibraryViewModelTest.kt` | 7 tests with FakeBookRepository |

## Tech Stack

- Kotlin 2.1.0
- Compose Multiplatform 1.7.3
- Material 3
- Koin 4.1.1 (koin-core, koin-compose)
- kotlinx-coroutines-test 1.9.0
- Gradle 8.10

## Run the App

```bash
./gradlew run
```

## Run the Tests

```bash
./gradlew test
```

## Tutorial

This project is part of the **Kotlin Desktop** tutorial series.

Taught by CelesteAI
