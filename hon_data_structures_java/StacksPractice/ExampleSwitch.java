//import java.util.Stack;  //Stack is deprecated  but it still works like a stack
/**
 * Example code with useful java constructs, switch, (and a bit on enum)
 * x: 
 * @author  Marina Peregrino 
 *
 * @version Oct 2022 
 * @version Oct 2023  slight modifications 
 */
public class ExampleSwitch 
{
    /* ExampleUsefulStackPractice methods: */

    //Switch Expression
    public enum Day { SUNDAY, MONDAY, TUESDAY,
        WEDNESDAY, THURSDAY, FRIDAY, SATURDAY; }  // enum is useful, and has many more features than shown here.  

    public static void yieldExample2(Day day)
    {                          
        /**/
        int numLetters = switch (day) {
                case MONDAY, FRIDAY, SUNDAY -> {
                        System.out.println(6);
                        yield 6;
                    }
                case TUESDAY -> {
                        System.out.println(7);
                        yield 7;
                    }
                case THURSDAY, SATURDAY -> {
                        System.out.println(8);
                        yield 8;
                    }
                case WEDNESDAY -> {
                        System.out.println(9);
                        yield 9;
                    }
                default -> {
                        throw new IllegalStateException("Invalid day: " + day);
                    }
            };  
        System.out.println(day + " has "+ numLetters);                  
        /**/
    }

    //Switch Expression
    public static void yieldExample1(Day day){                          
        /**/
        int numLetters = switch (day) {
                case MONDAY:
                case FRIDAY:
                case SUNDAY:
                    System.out.println(6);
                    yield 6;
                case TUESDAY:
                    System.out.println(7);
                    yield 7;
                case THURSDAY:
                case SATURDAY:
                    System.out.println(8);
                    yield 8;
                case WEDNESDAY:
                    System.out.println(9);
                    yield 9;
                default:
                    throw new IllegalStateException("Invalid day: " + day);
            };
        System.out.println(day + " has " + numLetters + " letters");       
        /**/
    } 

    //Switch Expression
    public static void arrowExample(Day day){                               
        /**/
        //case label_1, label_2, ..., label_n -> expression;|throw-statement;|block 

        System.out.println(day + " has "+ 
            switch (day) {
                case MONDAY, FRIDAY, SUNDAY -> 6;
                case TUESDAY                -> 7;
                case THURSDAY, SATURDAY     -> 8;
                case WEDNESDAY              -> 9;
                default -> throw new IllegalStateException("Invalid day: " + day);
            }
            + " letters");                                                      
        /**/
    }

    public static void switchStatement(String day){

        // If you are using Java SE 14  or later version try the switch expressions 
        // https://openjdk.org/jeps/361
        //
        // https://blogs.oracle.com/javamagazine/post/new-switch-expressions-in-java-12
        // 
        // Later versions of BlueJ will have later version of Java, 5.03 does not.  
        // 
        // 
        System.out.print(day + " has ");
        switch(day){ // can switch on a string, or any integer type 
                case"Monday":  case "Friday":  
            case "Sunday": // example of fall through
                System.out.print("6");
                break; 
            case "Tuesday":   
                System.out.print("7");
                break; 
            case "Thursday":   case "Saturday":    
                System.out.print("8");
                break; 
            case "Wednesday": 
                System.out.print("9");
                break; 
            default:
                throw new IllegalStateException("Invalid day: " + day);
        }
        System.out.print(" letters."); 
    }

    public static void main(String [] args) {
        switchStatement("Monday");
        //System.out.println("yield example 1");
        yieldExample1(Day.MONDAY);

        //System.out.println("yield example 2");
        yieldExample2(Day.TUESDAY);

        //System.out.println("arrow example ");
        arrowExample(Day.WEDNESDAY); 
    }

}
