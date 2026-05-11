package com.yurii.pavlenko.app;

import java.util.Set;
import java.util.TreeSet;

/**
 * Application for managing a sorted and unique list of event attendees.
 */
public class EventManagerApp {

    public static void main(String[] args) {
        // TreeSet automatically sorts strings alphabetically and prevents duplicates.
        // We use the Set interface as the type for better flexibility (SOLID).
        Set<String> attendees = new TreeSet<>();

        // Add the first three registrants (the order of adding doesn't matter)
        attendees.add("Boris");
        attendees.add("Alexey");
        attendees.add("Victor");

        // Display the list of attendees in alphabetical order.
        // The toString() method of TreeSet will show elements in sorted order.
        System.out.println(attendees);
    }
}