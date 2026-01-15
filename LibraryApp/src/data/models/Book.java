package data.models;

import data.models.Book;

import java.util.ArrayList;

public class BookRepositoriesImpl implements BooksRepository{

    ArrayList<Book> bookList = new ArrayList<>();
    private int count;
    Book book;

    @Override
    public int getCount() {

        return bookList.size();
    }

    @Override
    public int addBook() {
        return 0;
    }

    @Override
    public Book findById(int id) {
        return null;
    }

    public Book save(Book book) {
        count++;
        bookList.add(book);
        bookList.get(count-1).setId(count);
        return book ;
    }

}