package com.grow.book_store.mapper;

import com.grow.book_store.dto.BookDto;
import com.grow.book_store.entity.Book;

import java.util.List;

public class BookMapper {

    public static BookDto toDto(Book book) {
        return new BookDto(book.bookId(), book.name(), book.price(), book.author(), book.description());
    }

    public static Book toEntity(BookDto book) {
        return new Book(book.bookId(), book.name(), book.price(), book.author(), book.description());
    }

    public static List<BookDto> toDtos(List<Book> books) {
        return books.stream().map(book -> toDto(book)).toList();
    }

    public static List<Book> toEntities(List<BookDto> books) {
        return books.stream().map(book -> toEntity(book)).toList();
    }
}
