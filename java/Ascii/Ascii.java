package Ascii;
import java.util.ArrayList;
import java.util.TreeMap;

public class Ascii {
    static void main() {

        TreeMap<Integer, String> map = new TreeMap<>(); //Treemap always sort the key in order
        createMap(map, "1984");
        createMap(map, "The Catcher in the Rye");
        createMap(map, "Moby Dick");
        createMap(map, "To Kill a Mockingbird");

        System.out.println(map.values());
    }

    public static int calculateAscii(String bookName) {
        int sum = 0;
        for (char letter: bookName.toCharArray()) { //this turns the string to a character array
            // and lets letter iterate through the array
            if (Character.isDigit(letter)) {
                sum += Character.getNumericValue(letter);
            } else {
                sum += (int) letter;
            }
        }
        return sum;
    }

    //this method takes in a map, adds the sum to the key and adds bookname to the value
    public static void createMap(TreeMap<Integer, String> map, String bookname) {
        int sum = calculateAscii(bookname);
        map.put(sum, bookname);
    }
}
