package com.grow.book_store.service;

import com.grow.book_store.dto.BookDto;
import com.grow.book_store.entity.Book;
import com.grow.book_store.mapper.BookMapper;
import com.grow.book_store.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    private BookRepository bookRepository;

    @Autowired
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public BookDto getBook(String bookId) {
        return BookMapper.toDto(this.bookRepository.findBookByBookId(bookId));
    }

    @Override
    public List<BookDto> getAllBook() {
        return BookMapper.toDtos(this.bookRepository.findAll());
    }

    @Override
    public BookDto CreateBook(BookDto book) {
        Book bookResponse = this.bookRepository.save(BookMapper.toEntity(book));
        return BookMapper.toDto(bookResponse);
    }

    @Override
    public BookDto updateBook(BookDto book) {
        Book bookResponse = this.bookRepository.save(BookMapper.toEntity(book));
        return BookMapper.toDto(bookResponse);
    }

    @Override
    public boolean deleteBook(String bookId) {
        this.bookRepository.deleteBookByBookId(bookId);
        return true;
    }

    @Override
    public List<BookDto> addAll(List<BookDto> books) {
        List<Book> booksRespnse = this.bookRepository.saveAll(BookMapper.toEntities(books));
        return BookMapper.toDtos(booksRespnse);
    }
}
