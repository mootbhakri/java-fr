// Note: In a real setup, create folder com/library/books/ and place Book.java inside it.
// For single-file demo, the package concept is illustrated within one file.
package com.library.books;
class Book {
    String title;
    String author;
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
    public void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}
