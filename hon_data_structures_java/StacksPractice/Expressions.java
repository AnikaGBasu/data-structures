import java.util.Stack;

/**
 * Write a description of class Expressions here.
 * 
 * @author Anu Datar
 * @version 10/27/2017
 * 
 * @author Marina Peregrino 
 * @version Oct 2023 
 * Slight modifications for Honors Data Structures and tests 
 */

public class Expressions
{
    // parenthesis matching : An expression is saidh to be balanced if
    // every opener has a corresponding closer, in the right order
    // {, [ or ( are the only types of brackets allowed
    // @param   expression containing operands operators 
    //          and any of the 3 supportedbrackets
    // @return  true is the parenthesis are balanced         
    //          false otherwise
    public static boolean matchParenthesis(String expression) {
        Stack<Character> stack = new Stack<>();
        for (char ch : expression.toCharArray()) 
        {
            switch (ch) {
                case '(': case '[': case '{':
                    stack.push(ch);
                    break;
                case ')':
                    if (stack.isEmpty() || stack.pop() != '(') 
                    {
                        return false;
                    }
                    break;
                case ']':
                    if (stack.isEmpty() || stack.pop() != '[')
                    {
                        return false;
                    }
                    break;
                case '}':
                    if (stack.isEmpty() || stack.pop() != '{')
                    {
                        return false;
                    }
                    break;
                default:
                    // ignore all other characters
            }
        }
        return stack.isEmpty();
    }
    // returns a string in postfix form 
    // if given an expression in infix form as a parameter
    // does this conversion using a Stack
    // @param expr valid expression in infix form
    // @return equivalent expression in postfix form
    //
    // Optional for Honors Data Structures 
    public static String infixToPostfix(String expr)
    {
        Stack<Double> postFix = new Stack<Double>();
        String strPostfix = "";

        throw new RuntimeException("Add code; write the method.");
    }

    
    // returns the value of an expression in postfix form
    // does this computation using a Stack
    // @param expr valid expression in postfix form
    // @return value of the expression
    // @precondition postfix expression  
    //               contains numbers and operators + - * / and %
    //               and that operands and operators are separated by spaces
    public static double evalPostfix(String expr)
    {
        Stack<Double> postfixOperands = new Stack<Double>();
        String[] tokens = expr.split(" +");

        for (String token : tokens)
        {
            switch (token)
            {
                case "+":
                {
                    double b = postfixOperands.pop();
                    double a = postfixOperands.pop();
                    postfixOperands.push(a + b);
                    break;
                }
                case "-":
                {
                    double b = postfixOperands.pop();
                    double a = postfixOperands.pop();
                    postfixOperands.push(a - b);
                    break;
                }
                case "*":
                {
                    double b = postfixOperands.pop();
                    double a = postfixOperands.pop();
                    postfixOperands.push(a * b);
                    break;
                }
                case "/":
                {
                    double b = postfixOperands.pop();
                    double a = postfixOperands.pop();
                    postfixOperands.push(a / b);
                    break;
                }
                case "%":
                {
                    double b = postfixOperands.pop();
                    double a = postfixOperands.pop();
                    postfixOperands.push(a % b);
                    break;
                }
                default:
                    postfixOperands.push(Double.parseDouble(token));
                    break;
            }
        }

        return postfixOperands.pop();
    }


    

    // Tester to check if infix to postfix and evaluate postfix work well
    public static void main(String[] args)
    {
        /**/
        // test postfix evaluation 
        testEval ("3 2 +", 5);
        testEval ("3 2 -", 1);
        testEval ("3 2 *", 6);
        testEval ("3 2 /", 3.0/2.0); 
        testEval("2 3 %", 2);

        testEval ("3 2 + 1 * 2 2 * +", 9); 
        // Tests postfix
        String expr = "5 2 % 3 2 * + 4 2 / -";  
        testEval(expr, 5);
        /**/

        

        // Tests infix and postfix 
        /**/

        String exp = "2 + 3 * 4";
        test(exp, 14);

        exp = "8 * 12 / 2";
        test(exp, 48);

        exp = "5 % 2 + 3 * 2 - 4 / 2";
        test(exp, 5);   
        /**/

        // test balanced expressions
        testBalanced("{ 2 + 3 } * ( 4 + 3 )", true);
        testBalanced("} 4 + 4 { * ( 4 + 3 )", false);
        testBalanced("[ [ [ ] ]", false);
        testBalanced("{ ( } )", false);
        testBalanced("( ( ( ) ) )", true);
    }

    /**
     * Tests infixToPostfix and evalPostfix; prints results to console.
     * 
     * @param   expr    the valid infix arithmetic expression.  
     * @param   expect  the expected result.  
     */
    public static void test(String expr, double expect)
    {
        String post = infixToPostfix(expr);        
        double val = evalPostfix(post);

        System.out.println("Infix: " + expr);
        System.out.println("Postfix: " + post);
        System.out.println("Value: " + val);
        if (val == expect)
        {
            System.out.print("** Success! Great Job **");
        }
        else
        {
            System.out.print("** Oops! Something went wrong. ");
            System.out.println("Check your postfix and eval methods **");
        }
    }

    /**
     * Tests evalPostfix; prints results to console.
     * 
     * @param   expr    the valid infix arithmetic expression.  
     * @param   expect  the expected result.  
     */
    public static boolean testEval(String expr, double expect)
    {
        final double ACCURACY = java.lang.Float.MIN_NORMAL; 

        double val = Expressions.evalPostfix(expr);
        System.out.println("Postfix: " + expr);
        System.out.println("Expected Value: " + expect + " Calculated: "+val);

        if (Math.abs(val - expect) < ACCURACY)
        {
            System.out.println("** Success! Great Job **");
            return true;
        }
        else
        {
            System.out.print("** Oops! Something went wrong. " );
            System.out.println("Check your postfix method **");
            return false;
        }
    }

    /**
     * Tests matchParenthesis; prints results to console. 
     * 
     * @param   ex          The expression to be evaluated
     * @param   expected    true if ex is balanced, false if not.  
     */
    public static void testBalanced(String ex, boolean expected)
    {
        boolean act = matchParenthesis(ex);
        if (act == expected)
            System.out.println("** Success!: matchParenthesis(" + ex + ") returned " + act);
        else
        {
            System.out.print("** Oops! Something went wrong check : matchParen(" + ex + ")");
            System.out.println(" returned " + act + " but should have returned " + expected);
        }
    }
}
