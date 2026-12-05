package com.grow.book_store.entity;

import org.springframework.data.annotation.Id;

public record Book(@Id String bookId, String name, String price, String author, String description) {
}
