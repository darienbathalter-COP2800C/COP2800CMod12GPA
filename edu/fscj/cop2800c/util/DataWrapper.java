// DataWrapper.java
// Darien Bathalter
// 2026-11-30
// Generic wrapper that can hold and display any type of data object

package edu.fscj.cop2800c.util;

import java.util.List;

// Wraps a single value of any type T
public class DataWrapper<T> {
    private T value;

    // Constructor stores the wrapped value
    public DataWrapper(T value) {
        this.value = value;
    }

    // Returns the wrapped value
    public T getValue() {
        return value;
    }

    // Prints each wrapped value in the list on its own line
    public static <T> void displayList(List<DataWrapper<T>> list) {
        for (DataWrapper<T> element : list) {
            // getValue drills down to the object's toString
            System.out.println(element.getValue());
        }
    }
}
