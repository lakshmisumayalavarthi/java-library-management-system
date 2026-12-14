
package org.library;

import java.time.LocalDate;

public abstract class Item implements Borrowable {

    private String title;
    private String id;
    private LocalDate dueDate;
    private boolean borrowed;

    public Item(String title, String id) {
        this.title = title;
        this.id = id;
        this.borrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    @Override
    public void borrow() {
        borrowed = true;

        // Setting past date to demonstrate overdue items
        dueDate = LocalDate.now().minusDays(7);
    }

    @Override
    public void returnItem() {
        borrowed = false;
        dueDate = null;
    }

    public boolean isOverdue() {
        return borrowed &&
                dueDate != null &&
                LocalDate.now().isAfter(dueDate);
    }

    public abstract void displayDetails();
}
