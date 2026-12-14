
package org.library;

public class Book extends Item {

    private String author;

    public Book(String title, String id, String author) {
        super(title, id);
        this.author = author;
    }

    @Override
    public void displayDetails() {
        System.out.println("Book: " + getTitle());
        System.out.println("Author: " + author);
    }
}
