
/**
 * Various demonstrations and tests for the StringUtil 
 */

public class TestPalindrome{
    // The tester for checking that reverse and isPalindrome work well.
    /**
     * tests isPalindrome, which should use reverseString.  
     * 
     * @param   args    arguments from the command line.  
     */
    public static void main(String[] args)
    {
        String test = "Abc";
        System.out.println(test + " yields " + StringUtil.reverseString(test));

        test = "2024";
        System.out.println(test + " yields " + StringUtil.reverseString(test));
        test = "abcdefghijklmnopqrstuvwxyz";
        System.out.println(test + " yields " + StringUtil.reverseString(test));

        test =  "racecar";
        String test2 = "notapalindrome";

        if ( !("".equalsIgnoreCase(StringUtil.reverseString(""))) )
            System.out.println("** Oops Something went wrong. Check your reverse method **");

        if ( !("a".equalsIgnoreCase(StringUtil.reverseString("a"))) )
            System.out.println("** Oops Something went wrong. Check your reverse method **");

        if (!test.equalsIgnoreCase(StringUtil.reverseString(test)))
            System.out.println("** Oops Something went wrong. Check your reverse method **");
        else
            System.out.println("Success " + test + " matched " + StringUtil.reverseString(test));

        if (test2.equalsIgnoreCase(StringUtil.reverseString(test2)))
            System.out.println("** Oops Something went wrong. Check your reverse method **");

        int count =0; 
        String [] pals = {"", "a", "racecar", "wasitacatisaw", "neveroddoreven"};
        for (String a : pals){
            if (! StringUtil.isPalindrome(a)) {
                System.out.println("** Oops Something went wrong. Check your reverse method **");
                count++;
            }
            else 
                System.out.println("Success " + a + " matched " + StringUtil.reverseString(a));
        }

        String [] notPals = {"ab", "aaabcaaa", "notapalindrome"};
        for (String b : notPals){
            if (StringUtil.isPalindrome(b)) { 
                System.out.println("** Oops Something went wrong. Check your palindrome & reverse method **");
                count++;
            }
            else if (b.equals (StringUtil.reverseString(b))) {
                System.out.println("** Oops Something went wrong. Check your reverse method **");
                count++;
            }
            else {
                String reRev = StringUtil.reverseString(StringUtil.reverseString(b));
                if (b.equals(reRev)){
                    System.out.println("Success " + b + " different than " + StringUtil.reverseString(b));
                }
                else {
                    System.out.println("** Oops Something went wrong. Check your reverse method **");
                    count++;
                }
            }
        }

        System.out.println("errors " + count);

    }
}

