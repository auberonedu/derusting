import java.util.ArrayList;
import java.util.List;

public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String fish = "Salmon";

    // Find the length of the string
    System.out.println(fish.length());

    // Concatenate (add) two strings together and reassign the result
    String species = "Chinook";
    fish = species + " " + fish; 
    System.out.println(fish);
    // Find the value of the character at index 3
    System.out.println(fish.charAt(3));

    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    System.out.println(fish.contains("abc"));

    // Iterate over the characters of the string, printing each one on a separate line
    for (int i = 0; i < fish.length(); i++) {
      System.out.println(fish.charAt(i));
    }

    // Create an ArrayList of Strings and assign it to a variable
    List<String> list = new ArrayList<>();

    // Add multiple strings to the List (OK to do one-by-one)
    list.add("Chinook");
    list.add("Coho");
    list.add("Chum");
    list.add("Pink");
    list.add("Sockeye");

    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String types = String.join(", ", list);
    System.out.println(types);

    // Check whether two strings are equal
    String a = "Apple";
    String b = "Pear";

    System.out.println(a.equals(b));

    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
