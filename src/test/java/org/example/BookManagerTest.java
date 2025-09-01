package org.example;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class BookManagerTest {
    private BookManager bookManager;

    @BeforeEach
    void setup() {
        bookManager = new BookManager();
    }

    @Test
    @DisplayName("Test menambahkan buku")
    void testAddBook() {
        Book buku = new Book("Pemrograman", "Andi", 2020);
        bookManager.addBook(buku);
        assertEquals(1, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test menghapus buku yang ada")
    void testRemoveExistingBook() {
        Book buku = new Book("Basis Data", "Erlangga", 2021);
        bookManager.addBook(buku);

        boolean removed = bookManager.removeBook("Basis Data");
        assertTrue(removed);
        assertEquals(0, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test menghapus buku yang tidak ada")
    void testRemoveNonExistingBook() {
        Book buku = new Book("Algoritma", "Budi", 2022);
        bookManager.addBook(buku);

        boolean removed = bookManager.removeBook("Matematika");
        assertFalse(removed);
        assertEquals(1, bookManager.getBookCount());
    }

    @Test
    @DisplayName("Test mencari buku berdasarkan author")
    void testFindBooksByAuthor() {
        Book buku1 = new Book("Java Programming", "Andi", 2020);
        Book buku2 = new Book("Python Basics", "Andi", 2021);
        Book buku3 = new Book("Database Systems", "Budi", 2022);

        bookManager.addBook(buku1);
        bookManager.addBook(buku2);
        bookManager.addBook(buku3);

        List<Book> booksByAndi = bookManager.findBooksByAuthor("Andi");
        assertEquals(2, booksByAndi.size());
        assertTrue(booksByAndi.stream().allMatch(b -> b.getPenulis().equals("Andi")));
    }

    @Test
    @DisplayName("Test mendapatkan semua buku")
    void testGetAllBooks() {
        Book buku1 = new Book("Book 1", "Author 1", 2020);
        Book buku2 = new Book("Book 2", "Author 2", 2021);

        bookManager.addBook(buku1);
        bookManager.addBook(buku2);

        List<Book> allBooks = bookManager.getAllBooks();
        assertEquals(2, allBooks.size());
        assertTrue(allBooks.contains(buku1));
        assertTrue(allBooks.contains(buku2));
    }

    @Test
    @DisplayName("Test validasi judul null")
    void testAddBookWithNullTitle() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Book(null, "Author", 2020);
        });
    }

    @Test
    @DisplayName("Test validasi tahun invalid")
    void testAddBookWithInvalidYear() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Book("Title", "Author", 1999);
        });
    }
}