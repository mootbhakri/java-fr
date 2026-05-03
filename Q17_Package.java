import java.util.Scanner;
// In a real project:
// - com/library/books/Book.java contains the Book class with package com.library.books;
// - This file uses: import com.library.books.Book;
// For single-file demo, Book is defined here to show access pattern.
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
public class Q17_Package {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        System.out.print("Enter author name: ");
        String author = sc.nextLine();
        // Simulates: import com.library.books.Book;
        Book b = new Book(title, author);
        System.out.println("\n--- Book Details from Package ---");
        b.display();
        sc.close();
    }
}
