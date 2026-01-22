package com.collection.list;

import java.util.ArrayList;
import java.util.List;  // Using List interface for better abstraction
import java.util.Collection;
import java.util.Iterator;
import java.util.Collections;  // Added for sorting and other utilities

public class List_Demo {
    public static void main(String[] args) {
        // ============================================
        // 1. LIST CREATION & INITIALIZATION
        // ============================================

        // Good practice: Use the List interface type for declaration
        // This allows flexibility to change implementation later
        List<String> cities = new ArrayList<>();
        List<String> cities2 = new ArrayList<>();

        // ============================================
        // 2. BASIC OPERATIONS: CRUD
        // ============================================

        // Add elements to the list
        cities.add("New York");      // Appends to the end
        cities.add("Atlanta");
        cities.add("Dallas");
        cities.add("Madison");

        cities2.add("Dhaka");
        cities2.add("Barishal");
        System.out.println(cities);

        // Add element at specific position (index starts at 0)
        cities.addAll(2, cities2);    // Inserts at index 2

        System.out.println("Initial list of cities:");
        System.out.println(cities);
        System.out.println();

        // ============================================
        // 3. ACCESSING ELEMENTS
        // ============================================

        // Get element by index
        System.out.println("City at index 1: " + cities.get(1));

        // Find index of an element
        System.out.println("Index of 'Barishal': " + cities.indexOf("Barishal"));
        System.out.println("Last index of 'Atlanta': " + cities.lastIndexOf("Atlanta"));

        // Check if element exists
        System.out.println("Contains 'Dallas'? " + cities.contains("Dallas"));
        System.out.println("Contains 'Miami'? " + cities.contains("Miami"));

        // ============================================
        // 4. UPDATING ELEMENTS
        // ============================================

        // Update element at specific index
        cities.set(3, "Houston");    // Replace element at index 3
        System.out.println("\nAfter replacing index 3 with Houston:");
        System.out.println(cities);

        // ============================================
        // 5. REMOVING ELEMENTS
        // ============================================

        // Remove by index
        String removedCity = cities.remove(1);  // Removes and returns the element
        System.out.println("\nRemoved city at index 1: " + removedCity);

        // Remove by object
        boolean wasRemoved = cities.remove("Madison");
        System.out.println("Was 'Madison' removed? " + wasRemoved);

        System.out.println("List after removals: " + cities);

        // ============================================
        // 6. LIST PROPERTIES & UTILITIES
        // ============================================

        System.out.println("\nList size: " + cities.size());
        System.out.println("Is list empty? " + cities.isEmpty());

        // ============================================
        // 7. ITERATION METHODS
        // ============================================

        System.out.println("\nIterating using for-each loop:");
        for (String city : cities) {
            System.out.println("- " + city);
        }

        System.out.println("\nIterating using traditional for loop (useful when index is needed):");
        for (int i = 0; i < cities.size(); i++) {
            System.out.println(i + ": " + cities.get(i));
        }

        System.out.println("\nIterating using Iterator:");
        Iterator<String> iterator = cities.iterator();
        while (iterator.hasNext()) {
            System.out.println("> " + iterator.next());
        }

        // ============================================
        // 8. LIST MANIPULATION
        // ============================================

        // Sublist - creates a view of portion of the list
        List<String> subList = cities.subList(1, 3);
        System.out.println("\nSublist (index 1 to 2): " + subList);

        // Sort the list (natural ordering for Strings)
        Collections.sort(cities);
        System.out.println("Sorted list: " + cities);

        // Reverse the list
        Collections.reverse(cities);
        System.out.println("Reversed list: " + cities);

        // ============================================
        // 9. COLLECTION OPERATIONS (like original example)
        // ============================================

        Collection<String> westCoastCities = new ArrayList<>();
        westCoastCities.add("Seattle");
        westCoastCities.add("Portland");
        westCoastCities.add("Los Angeles");
        westCoastCities.add("San Francisco");
        westCoastCities.add("Dhaka");

        System.out.println("\nWest Coast cities: " + westCoastCities);

        // Add all elements from another collection
        List<String> allCities = new ArrayList<>(cities);
        allCities.addAll(westCoastCities);
        System.out.println("All cities (union): " + allCities);

        // Retain only common elements (intersection)
        List<String> commonCities = new ArrayList<>(cities);
        commonCities.retainAll(westCoastCities);
        System.out.println("Common cities (intersection): " + commonCities);

        // Remove all elements from another collection (difference)
        List<String> onlyEastCoast = new ArrayList<>(cities);
        onlyEastCoast.removeAll(westCoastCities);
        System.out.println("Only East Coast cities (difference): " + onlyEastCoast);

        // ============================================
        // 10. CLEARING AND CHECKING
        // ============================================

        // Clear the list
        List<String> tempList = new ArrayList<>(cities);
        tempList.clear();
        System.out.println("\nTemp list after clear - size: " + tempList.size());
        System.out.println("Is temp list empty? " + tempList.isEmpty());

        // ============================================
        // 11. ARRAY CONVERSION
        // ============================================

        // Convert list to array
        String[] cityArray = cities.toArray(new String[0]);
        System.out.println("\nConverted to array, first element: " + cityArray[0]);

        // ============================================
        // 12. BULK OPERATIONS
        // ============================================

        // Check if list contains all elements from another collection
        List<String> checkList = new ArrayList<>();
        checkList.add("New York");
        checkList.add("Chicago");
        System.out.println("\nContains all of [NY, Chicago]? " + cities.containsAll(checkList));

        // Remove multiple elements
        cities.removeAll(checkList);
        System.out.println("After removing [NY, Chicago]: " + cities);
    }
}
