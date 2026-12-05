package com.grow.book_store.service;

import com.grow.book_store.dto.BookDto;

import java.util.List;


public interface BookService {

    BookDto getBook(String bookId);

    List<BookDto> getAllBook();

    BookDto CreateBook(BookDto book);

    BookDto updateBook(BookDto book);

    boolean deleteBook(String bookId);

    List<BookDto> addAll(List<BookDto> books);
}
