package com.generics;

    /**
     * Demonstration class showcasing usage of generic Box and Pair classes.
     * Illustrates type-safe generic programming with multiple type parameters.
     */
    public class Demo3 {

        public static void main(String[] args) {

            // Create a Box instance with String (item type) and Integer (quantity)
            // Using diamond operator <> for type inference (Java 7+)
            Box<String, Integer> box = new Box<>();

            // Alternative: Explicit type declaration (pre-Java 7 style)
            // Box<String, Integer> box = new Box<String, Integer>();

            // Set box contents: "Food" as item type, 10 as quantity
            box.setBox("Food", 10);

            // Display box contents using getter methods
            System.out.println(box.getE() + " boxes of " + box.getT());

            // Create a Pair instance with Integer keys and String values
            Pair<Integer, String> p = new Pair<>();

            // Add key-value pair: key = box quantity (10), value = "Burgers"
            p.AddKeyValue(box.getE(), "Burgers");

            // Retrieve and display value using box quantity as key
            System.out.println("Each box contains " + p.getValue(box.getE()));
        }
    }

