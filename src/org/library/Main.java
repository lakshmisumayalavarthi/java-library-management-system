
package org.library;

public class Main {

    public static void main(String[] args) {

        // Step 1: Create books and DVDs

        Book book1 = new Book(
                "Java Programming",
                "B101",
                "James Gosling"
        );

        Book book2 = new Book(
                "Spring Boot",
                "B102",
                "Craig Walls"
        );

        Dvd dvd1 = new Dvd(
                "Java Tutorials",
                "D101",
                120
        );

        Dvd dvd2 = new Dvd(
                "Database Basics",
                "D102",
                90
        );

        // Step 2: Create a member

        Member member = new Member("Ammu");

        // Step 3: Borrow three items

        member.borrowItem(book1);
        member.borrowItem(book2);
        member.borrowItem(dvd1);

        // Step 4: Try to borrow a fourth item

        member.borrowItem(dvd2);

        // Step 5: Return one item

        System.out.println("\nReturning an item:");

        member.returnItem(book2);

        // Step 6: Find overdue items using lambda filter

        System.out.println("\nOverdue Items:");

        member.getBorrowedItems()
                .stream()
                .filter(item -> item.isOverdue())
                .forEach(item ->
                        System.out.println(item.getTitle())
                );
    }
}
