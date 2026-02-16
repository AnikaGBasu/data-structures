/**
 * Examples showing split
 * Example code with useful java constructs
 * 
 * @author  Marina Peregrino 
 *
 * @version Oct 2022 
 * @version Oct 2023  slight modifications 
 */
public class Example_Split {
    /**
     * Shows some strings and the results of the split method 
     * @param args
     */
    public static void main (String [] args){
        System.out.println();
        
        // each letter 
        System.out.println("Example using split:");
        String alpha = "abcdefghijklmnopqrstuvwxyz! alphabet";
        System.out.println(alpha);
        //split on empty string 
        String [] letters = alpha.split(""); // split on each character 
        System.out.println(java.util.Arrays.toString(letters));
        System.out.println();
        
        // each word 
        System.out.println("Another example using split:");
        String sentence = "Here  is   an    example    of   using split.";
        System.out.println(sentence);
        String [ ] words = sentence.split(" +");  //split on one or more spaces
        System.out.println(java.util.Arrays.toString(words));
        System.out.println();

    }
}
