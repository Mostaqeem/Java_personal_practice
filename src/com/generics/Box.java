package com.generics;

//Generic box type for Demo3

/**
 * @param <T> The type of the first element (often representing the content type)
 * @param <E> The type of the second element (often representing quantity or count)
 */
public class Box<T, E> {

    /**
     * The first element of the box, of generic type T.
     * This could represent items like "Apples", "Books", etc.
     */
    private T t;

    /**
     * The second element of the box, of generic type E.
     * This could represent quantities like Integer count, String description, etc.
     */
    private E e;

    /**
     * Sets both elements of the box simultaneously.
     * This method updates the internal state of the box with new values.
     *
     * @param t The new value for the first element (type T)
     * @param e The new value for the second element (type E)
     *
     * Example usage:
     * Box<String, Integer> box = new Box<>();
     * box.setBox("Apples", 10); // Stores "Apples" as T and 10 as E
     */
    public void setBox(T t, E e) {
        this.t = t; // Assign the first parameter to the instance variable t
        this.e = e; // Assign the second parameter to the instance variable e
    }

    /**
     * Retrieves the first element of the box.
     *
     * @return The current value of type T stored in the box
     *
     * Example:
     * String item = box.getT(); // Returns "Apples"
     */
    public T getT() {
        return t; // Return the first element
    }

    /**
     * Retrieves the second element of the box.
     *
     * @return The current value of type E stored in the box
     *
     * Example:
     * Integer count = box.getE(); // Returns 10
     */
    public E getE() {
        return e; // Return the second element
    }

    /**
     * Provides a string representation of the box's contents.
     * The format is: "{secondElement} boxes of type {firstElement}"
     *
     * @return A formatted string describing the box contents
     *
     * Example:
     * Box<String, Integer> box = new Box<>();
     * box.setBox("Apples", 10);
     * System.out.println(box); // Prints: "10 boxes of type Apples"
     *
     * Note: This method overrides the default toString() method from Object class
     */
    @Override
    public String toString() {
        // Concatenate the second element, descriptive text, and first element
        return e + " boxes of type " + t;
    }

    // Note: Consider adding these methods for better functionality:

    /**
     * Sets only the first element (T) of the box.
     * Useful when you want to update just one part of the box.
     *
     * @param t The new value for the first element
     */
    // public void setT(T t) {
    //     this.t = t;
    // }

    /**
     * Sets only the second element (E) of the box.
     * Useful when you want to update just one part of the box.
     *
     * @param e The new value for the second element
     */
    // public void setE(E e) {
    //     this.e = e;
    // }
}