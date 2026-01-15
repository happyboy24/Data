package model;


import data.repositories.BookRepositoriesImpl;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class BookTest {
    BookRepositoriesImpl bookRepositories;
    Book book;
    @BeforeEach
    public void setUp() {
        bookRepositories = new BookRepositoriesImpl();
    }

    @Test
    public void new_Book_Repositories_IsEmpty_Test() {
        Book book = new Book();
        bookRepositories.save(book);
        Assert.assertEquals(0, bookRepositories.getCount());
    }

    @Test
    public void addBookCountIsOne_Test() {
        Book book = new Book();
        bookRepositories.save(book);
        Assert.assertEquals(1L, bookRepositories. getCount());

    }
    @Test
    public void SaveBook_FindBookById_returnBook_Test() {
        Book book = new Book();
        bookRepositories.save(book);
        Book book2 = new Book();
        bookRepositories.save(book2);
        int bookList = bookRepositories.findById(book2);
        Assert.assertEquals(2L, bookRepositories.getCount());
    }




}