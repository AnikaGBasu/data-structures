import java.util.Stack;

public class StringUtil
{
    // reverse a string using a Stack 
    public static String reverseString(String str)
    {
        Stack<Character> stack = new Stack<>();

        // Push all characters onto the stack
        for (int i = 0; i < str.length(); i++)
        {
            stack.push(str.charAt(i));
        }

        // Pop them back to build the reversed string
        String reversed = "";
        while (!stack.isEmpty())
        {
            reversed += stack.pop(); // append last-in character
        }

        return reversed;
    }

    // must use reverse written above
    public static boolean isPalindrome(String s)
    {
        if (s == null)
        {
            return false;
        } // handle null safely
        String reversed = reverseString(s);
        return s.equalsIgnoreCase(reversed);
    }

    // The tester for checking that reverse and isPalindrome work well.
    public static void main(String[] args)
    {
        String test =  "racecar";
        String test2 = "notapalindrome";

        if ( !("".equalsIgnoreCase(reverseString(""))) )
            System.out.println("** Oops Something went wrong. Check your reverse method **");

        if ( !("a".equalsIgnoreCase(reverseString("a"))) )
            System.out.println("** Oops Something went wrong. Check your reverse method **");

        if (!test.equalsIgnoreCase(reverseString(test)))
            System.out.println("** Oops Something went wrong. Check your reverse method **");
        else
            System.out.println("Success " + test + " matched " + reverseString(test));

        if (test2.equalsIgnoreCase(reverseString(test2)))
            System.out.println("** Oops Something went wrong. Check your reverse method **");

        // Additional palindrome checks
        System.out.println("isPalindrome(\"racecar\") → " + isPalindrome("racecar"));   // true
        System.out.println("isPalindrome(\"hello\") → " + isPalindrome("hello"));       // false
    }
}
