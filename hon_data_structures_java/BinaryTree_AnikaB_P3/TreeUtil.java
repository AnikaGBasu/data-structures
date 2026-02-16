import java.util.*;
/**
 * TreeUtil contains the following methods for manipulating binary trees:
 * 
 * leftmost
 * rightmost
 * maxDepth
 * createRandom
 * countNodes
 * countLeaves
 * preOrder
 * inOrder
 * postOrder
 * fillList
 * saveTree
 * buildTree
 * loadTree
 * twentyQuestionsRound
 * twentyQuestions
 * copy
 * sameShape
 * createDecodingTree
 * insertMorse
 * decodeMorse
 * 
 * @author Anika Basu .- -. .. -.- .-
 * @version 11/9/25
 *
 */ 
public class TreeUtil
{
    //used to prompt for command line input
    private static Scanner in = new Scanner(System.in);
    private static final boolean debug = false;


    /**
     * leftmost returns the value in the leftmost node of the tree.  
     * It is implemented iteratively.
     * precondition: t is non-empty
     * @param t is the tree whose leftmost node is to be found
     * @return the VALUE in the leftmost node of t.
     */
    public static Object leftmost(TreeNode t) {
        //if (t == null) return null;
        while (t.getLeft() != null) {
            t = t.getLeft();
        }
        return t.getValue();
    }

    /**
     * rightmost returns the value in the rightmost node of the tree.  It is 
     * implemented recursively
     * precondition:  t is non-empty
     * @param t is the tree whose rightmost node is to be found
     * @return the VALUE in the rightmost node of t.
     */
    public static Object rightmost(TreeNode t) {
        if (t == null) return null;
        if (t.getRight() == null) {
            return t.getValue();
        }
        return rightmost(t.getRight());
    }

    /**
     * maxDepth calculates the maximum depth of a binary tree.  An empty tree has 
     * depth of 0 and a tree with one node has a depth of 1
     * @param t a pointer to the root of a tree whose depth is to be calculated
     * @return the depth of the tree rooted at t
     */
    public static int maxDepth(TreeNode t) {
        if (t == null) return 0;
        int leftDepth = maxDepth(t.getLeft());
        int rightDepth = maxDepth(t.getRight());
        return Math.max(leftDepth, rightDepth) + 1;
    }

    /**
     * create a random tree of the specified depth.  No attempt to balance the tree
     * is provided.
     * @param depth of the tree
     * @return TreeNode object that points to the generated tree
     */
    public static TreeNode createRandom(int depth)
    {
        if (Math.random() * Math.pow(2, depth) < 1)
            return null;
        return new TreeNode(((int)(Math.random() * 10)),
            createRandom(depth - 1),
            createRandom(depth - 1));
    }

    /**
     * counts the number of nodes (including leaves) that are in the tree rooted at t
     * @param t the root of the tree
     * @return the number of nodes in the tree rooted at t
     */
    public static int countNodes(TreeNode t) {
        if (t == null) {
            return 0;
        }
        return 1 + countNodes(t.getLeft()) + countNodes(t.getRight());
    }
    /**
     * counts the number of leaves in the tree rooted at t
     * @param t the root of the binary tree
     * @return the number of leaves in the tree
     */
    public static int countLeaves(TreeNode t) {
        if (t == null) {
            return 0;
        }
        if (t.getLeft() == null && t.getRight() == null) {
            return 1;
        }
        return countLeaves(t.getLeft()) + countLeaves(t.getRight());
    }
    /**
     * perform a pre-order traversal of the binary tree rooted at t, lighting
     * up the nodes on the display as the traversal takes place
     * @param t the root of the tree to traverse
     * @param display the display that will show the traversal
     * postcondition: each node in t has been lit up on display
     */
    public static void preOrder(TreeNode t, TreeDisplay display) {
        if (t == null) {
            return;
        }
        display.visit(t);
        preOrder(t.getLeft(), display);
        preOrder(t.getRight(), display);
    }

    /**
     * perform an in-order traversal of the binary tree rooted at t, lighting
     * up the nodes on the display as the traversal takes place
     * @param t the root of the tree to traverse
     * @param display the display that will show the traversal
     * postcondition: each node in t has been lit up on display
     */
    public static void inOrder(TreeNode t, TreeDisplay display) {
        if (t == null) {
            return;
        }
        inOrder(t.getLeft(), display);
        display.visit(t);
        inOrder(t.getRight(), display);
    }

    /**
     * perform a post-order traversal of the binary tree rooted at t, lighting
     * up the nodes on the display as the traversal takes place
     * @param t the root of the tree to traverse
     * @param display the display that will show the traversal
     * postcondition: each node in t has been lit up on display
     */
    public static void postOrder(TreeNode t, TreeDisplay display) {
        if (t == null) {
            return;
        }
        postOrder(t.getLeft(), display);
        postOrder(t.getRight(), display);
        display.visit(t);
    }
    
        /**
     * Fills a list with the values of a binary tree rooted at t using a
     * pre-order traversal, adding the string "$" to the list whenever
     * a null pointer is encountered.
     *
     * @param t the root of the tree
     * @param list the list to be filled with values from the tree
     */
    public static void fillList(TreeNode t, List<String> list) {
        if (t == null) {
            list.add("$");
            return;
        }
        list.add(t.getValue().toString());
        fillList(t.getLeft(), list);
        fillList(t.getRight(), list);
    }

    /**
     * Saves a binary tree to a file using the FileUtil utility class.
     * The tree is traversed in pre-order, and null children are recorded
     * as "$" markers.
     *
     * @param fileName the name of the file to create to hold the data values
     * @param t the root of the tree to save
     */
    public static void saveTree(String fileName, TreeNode t) {
        List<String> list = new ArrayList<String>();
        fillList(t, list);
        FileUtil.saveFile(fileName, list.iterator());
    }
    
    /**
     * Builds a binary tree from a valid pre-order traversal description.
     * Null nodes are indicated by "$" markers in the input iterator.
     *
     * @param it the iterator over the tree description
     * @return the root of the reconstructed tree
     */
    public static TreeNode buildTree(Iterator<String> it) {
        if (!it.hasNext()) {
            return null;
        }
        String value = it.next();
        if (value.equals("$")) {
            return null;
        }
        TreeNode left = buildTree(it);
        TreeNode right = buildTree(it);
        return new TreeNode(value, left, right);
    }

    /**
     * Reads a text file containing a serialized tree and reconstructs
     * the binary tree from it. The file must use "$" markers to denote
     * null nodes.
     *
     * @param fileName the name of the file that describes a binary tree
     * @return the root of the reconstructed binary tree
     */
    public static TreeNode loadTree(String fileName) {
        Iterator<String> it = FileUtil.loadFile(fileName);
        return buildTree(it);
    }

    /**
     * utility method that waits for a user to type text into Std Input and then press enter
     * @return the string entered by the user
     */
    private static String getUserInput()
    {
        return in.nextLine();
    }
    /**
     * plays a single round of 20 questions
     * postcondition:  plays a round of twenty questions, asking the user questions as it
     *                 walks down the given knowledge tree, lighting up the display as it goes;
     *                 modifies the tree to include information learned.
     * @param t a pointer to the root of the game tree
     * @param display which will show the progress of the game
     */
    private static void twentyQuestionsRound(TreeNode t, TreeDisplay display)
    {
        display.visit(t);

        // If leaf --> make a guess
        if (t.getLeft() == null && t.getRight() == null) {

            System.out.println("Is it " + t.getValue() + "? (yes/no)");
            String ans = getUserInput().trim().toLowerCase();

            if (ans.equals("yes")) {
                System.out.println("I win!");
                return;
            }

            // Incorrect --> gather new info
            System.out.println("I give up. Who/what is it?");
            String correct = getUserInput().trim();

            System.out.println("What question would distinguish " + correct +
                            " from " + t.getValue() + "?");
            String question = getUserInput().trim();

            // Build new structure:
            //    question?
            //        yes → correct answer
            //        no  → old guess

            TreeNode oldGuess = new TreeNode(t.getValue());
            TreeNode newAnswer = new TreeNode(correct);

            t.setValue(question);
            t.setLeft(newAnswer);
            t.setRight(oldGuess);

            System.out.println("Got it — I'll remember that!");
            return;
        }

        // INTERNAL NODE --> ask the question
        System.out.println(t.getValue() + " (yes/no)");
        String ans = getUserInput().trim().toLowerCase();

        if (ans.equals("yes")) {
            twentyQuestionsRound(t.getLeft(), display);
        } else {
            twentyQuestionsRound(t.getRight(), display);
        }
    }

    /** 
     * plays a game of 20 questions
     * Begins by reading in a starting file and then plays multiple rounds
     * until the user enters "quit".  Then the final tree is saved
     */
    public static void twentyQuestions()
    {
        // Load initial tree
        System.out.println("Loading knowledge tree from knowledge.txt...");
        TreeNode root = loadTree("knowledge.txt");

        TreeDisplay display = new TreeDisplay();
        display.displayTree(root);

        while (true) {
            System.out.println("\nThink of a person or thing and press enter, or type 'quit'.");
            String input = getUserInput().trim().toLowerCase();

            if (input.equals("quit")) break;

            twentyQuestionsRound(root, display);
        }

        // Save updated tree at the end
        System.out.println("Saving knowledge tree to knowledge.txt...");
        saveTree("knowledge.txt", root);
        System.out.println("Done!");
    }

    /**
     * copy a binary tree
     * @param t the root of the tree to copy
     * @return a new tree, which is a complete copy
     *         of t with all new TreeNode objects
     *         pointing to the same values as t (in the same order, shape, etc)
     */
    public static TreeNode copy(TreeNode t) {
        if (t == null) {
            return null;
        }
        TreeNode leftCopy = copy(t.getLeft());
        TreeNode rightCopy = copy(t.getRight());
        return new TreeNode(t.getValue(), leftCopy, rightCopy);
    }
    
    /**
     * tests to see if two trees have the same shape, but not necessarily the
     * same values.  Two trees have the same shape if they have TreeNode objects
     * in the same locations relative to the root
     * @param t1 pointer to the root of the first tree
     * @param t2 pointer to the root of the second tree
     * @return true if t1 and t2 describe trees having the same shape, false otherwise
     */
    public static boolean sameShape(TreeNode t1, TreeNode t2) {
        if (t1 == null && t2 == null) {
            return true;
        }
        if (t1 == null || t2 == null) {
            return false;
        }
        return sameShape(t1.getLeft(), t2.getLeft())
                && sameShape(t1.getRight(), t2.getRight());
    }

    /**
     * Generate a tree for decoding Morse code
     * @param display the display that will show the decoding tree
     * @return the decoding tree
     */
    public static TreeNode createDecodingTree(TreeDisplay display)
    {
        TreeNode tree = new TreeNode("Morse Tree");
        display.displayTree(tree);
        insertMorse(tree, "a", ".-", display);
        insertMorse(tree, "b", "-...", display);
        insertMorse(tree, "c", "-.-.", display);
        insertMorse(tree, "d", "-..", display);
        insertMorse(tree, "e", ".", display);
        insertMorse(tree, "f", "..-.", display);
        insertMorse(tree, "g", "--.", display);
        insertMorse(tree, "h", "....", display);
        insertMorse(tree, "i", "..", display);
        insertMorse(tree, "j", ".---", display);
        insertMorse(tree, "k", "-.-", display);
        insertMorse(tree, "l", ".-..", display);
        insertMorse(tree, "m", "--", display);
        insertMorse(tree, "n", "-.", display);
        insertMorse(tree, "o", "---", display);
        insertMorse(tree, "p", ".--.", display);
        insertMorse(tree, "q", "--.-", display);
        insertMorse(tree, "r", ".-.", display);
        insertMorse(tree, "s", "...", display);
        insertMorse(tree, "t", "-", display);
        insertMorse(tree, "u", "..-", display);
        insertMorse(tree, "v", "...-", display);
        insertMorse(tree, "w", ".--", display);
        insertMorse(tree, "x", "-..-", display);
        insertMorse(tree, "y", "-.--", display);
        insertMorse(tree, "z", "--..", display);
        return tree;
    }
    /**
     * helper method for building a Morse code decoding tree.
     * postcondition:  inserts the given letter into the decodingTree,
     *                 in the appropriate position, as determined by
     *                 the given Morse code sequence; lights up the display
     *                 as it walks down the tree
     * @param decodingTree is the partial decoding tree
     * @param letter is the letter to add
     * @param code is the Morse code for letter
     * @param display is the display that will show progress as the method walks 
     *        down the tree
     */
    private static void insertMorse(TreeNode decodingTree, String letter,
                                    String code, TreeDisplay display) {
        TreeNode current = decodingTree;
        //display.visit(current);
        
        for (int i = 0; i < code.length(); i++) {
            char symbol = code.charAt(i);

            if (symbol == '.') {
                if (current.getLeft() == null) {
                    current.setLeft(new TreeNode(""));
                }
                current = current.getLeft();
            } else if (symbol == '-') {
                if (current.getRight() == null) {
                    current.setRight(new TreeNode(""));
                }
                current = current.getRight();
            }

            //display.visit(current);
        }

        current.setValue(letter);
    }
    /**
     * decodes Morse code by walking the decoding tree according to the input code
     * @param decodingTree is the Morse code decoding tree
     * @param cipherText is Morse code consisting of dots, dashes, and spaces
     * @param display is the display object that will show the decoding progress
     * @return the string represented by cipherText
     */
    public static String decodeMorse(TreeNode decodingTree,
                                     String cipherText, TreeDisplay display) {
        String result = "";
        TreeNode current = decodingTree;

        for (int i = 0; i < cipherText.length(); i++) {
            char symbol = cipherText.charAt(i);

            if (symbol == '.') {
                current = current.getLeft();
            } else if (symbol == '-') {
                current = current.getRight();
            } else if (symbol == ' ') {
                // end of a letter
                if (current != null && current.getValue() != null) {
                    result = result + current.getValue();
                }
                current = decodingTree;
            }

            if (current != null) {
                display.visit(current);
            }
        }

        // add the final letter after the loop
        if (current != null && current.getValue() != null) {
            result = result + current.getValue();
        }

        return result;
    }
    /**
    * optional work
    */
    public static Number eval(TreeNode expTree, TreeDisplay display)
    {
        throw new RuntimeException("Write ME!");
    }
    /**
    * optional work
    */
    public static TreeNode createExpressionTree(String exp)
    {
        throw new RuntimeException("Write ME!");
    }

//     /**
//      * debug printout
//      * postcondition: out is printed to System.out
//      * @param out the string to send to System.out
//      */
//     
//     private static void debugPrint(String out)
//     {
//         if(debug) System.out.println("debug: " + out);
//     }
}