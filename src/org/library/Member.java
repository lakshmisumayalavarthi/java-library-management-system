
package org.library;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private String name;

    private List<Item> borrowedItems = new ArrayList<>();

    public Member(String name) {
        this.name = name;
    }

    public void borrowItem(Item item) {

        if (borrowedItems.size() >= 3) {
            System.out.println("Cannot borrow more than 3 items!");
            return;
        }

        if (item.isBorrowed()) {
            System.out.println("Item is already borrowed!");
            return;
        }

        item.borrow();
        borrowedItems.add(item);

        System.out.println(name + " borrowed " + item.getTitle());
    }

    public void returnItem(Item item) {

        if (borrowedItems.remove(item)) {

            item.returnItem();

            System.out.println(name + " returned " + item.getTitle());

        } else {
            System.out.println("Item was not borrowed by this member!");
        }
    }

    public List<Item> getBorrowedItems() {
        return borrowedItems;
    }
}
