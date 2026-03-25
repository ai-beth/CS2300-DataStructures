
import java.util.Stack;

public class StackPractice {
    static String removeAdjacentDuplicates(String s) {
        // Given a string consisting of lowercase English letters, remove two adjacent and equal letters.
        // The resulting string may contain more pairs of adjacent duplicates.
        // Return the final string after all such duplicate removals have been made.
        // Use Stack<Character>
        Stack<Character> letters = new Stack<>();

        // Iterate over each character in the input string
        for( int i = 0; i < s.length(); i++){

            // Get the current character
            char c = s.charAt(i);

            // If the stack is not empty and the top character is the same as the current character, pop it
            if (!letters.isEmpty() && letters.peek() == c)
                letters.pop();

            else letters.push(c); //else push it

        }

        // Initialize an empty string to build the final result
        //Auto changed it to StringBuilder because of IntelliJ recommendation
        StringBuilder result = new StringBuilder();

        // While the stack is not empty, pop each character from the stack
        // and add it to the result string to maintain original order
        while (!letters.isEmpty()) {
            result.insert(0, letters.pop());
        }

        // Return the final string after all adjacent duplicates have been removed
        return result.toString();
    }


    public static String backspaceString(String s){
        // Given a string that contains one more backspace character '#',
        // return a new string after backspacing.
        // Use Stack<Character>
        Stack<Character> letters = new Stack<>();

        // Iterate through each character in the input string
        for (int i = 0; i < s.length(); i++) {

            //Get the current character
            char c = s.charAt(i);

            // Check if the current character is the backspace symbol and that the stack isn't empty
            if (c == '#') {
                if (!letters.isEmpty())
                    letters.pop(); // Remove the last character
            }

            else letters.push(c); // Push characters that aren't '#'

        }

        // Initialize an empty string to build the final result
        // Auto changed it to StringBuilder because of IntelliJ recommendation
        StringBuilder result = new StringBuilder();
        while (!letters.isEmpty()) {
            result.insert(0, letters.pop());
        }

        //return the results as a strign
        return result.toString();
    }

    public static boolean backspaceEqual(String s, String t) {
        // Given two strings s and t,
        // return true if they are equal when both are typed into empty text editors.
        // '#' means a backspace character.
        // Note that after backspacing an empty text, the text will continue empty.
        // Nothing for you to do here.

        return backspaceString(s).equals(backspaceString(t));
    }
    public static void main(String[] args) {
        System.out.println("testing removeAdjacentDuplicates()...");
        System.out.println(removeAdjacentDuplicates("abbaca")); // ca
        // explanation for the test above: "bb" removed. Then "aa" removed.
        System.out.println(removeAdjacentDuplicates("azxxzy")); // ay
        System.out.println(removeAdjacentDuplicates("abab")); // abab
        System.out.println(removeAdjacentDuplicates("abbb")); // ab
        System.out.println(removeAdjacentDuplicates("aabbbccd")); // bd

        System.out.println("testing backspaceEqual()...");
        System.out.println(backspaceEqual("ab#c", "ad#c")); // true
        System.out.println(backspaceEqual("ab##", "c#d#")); // true
        System.out.println(backspaceEqual("a#c", "b")); // false
        System.out.println(backspaceEqual("y#fo##f", "y#f#o##f")); // true
    }
}
