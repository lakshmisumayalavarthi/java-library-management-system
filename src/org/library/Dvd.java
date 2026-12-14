
package org.library;

public class Dvd extends Item {

    private int duration;

    public Dvd(String title, String id, int duration) {
        super(title, id);
        this.duration = duration;
    }

    @Override
    public void displayDetails() {
        System.out.println("DVD: " + getTitle());
        System.out.println("Duration: " + duration + " minutes");
    }
}
