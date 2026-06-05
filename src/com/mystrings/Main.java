/**
 *  Java program to demonstrate method repeat() and trim() of String class.
 */

package com.mystrings;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating an initialized string instance.
        String str = "I am a string. ";

        //  Changing the string with method indent.
        str = str.repeat(4).trim();

        // Printing the value of str.
        System.out.println(str); // Output: I am a string. I am a string. I am a string. I am a string.

    }
}
