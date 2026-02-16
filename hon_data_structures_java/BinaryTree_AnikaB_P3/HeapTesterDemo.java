import java.util.List;
import java.util.Scanner;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Iterator;
/**
 * Has methods to demonstrate each HeapUtils ability.
 * 
 * @author  Marina Peregrino
 *   With assistance from 
 *
 * @version Jan 2022 
 */
public class HeapTesterDemo 
{
    static Scanner in = new Scanner(System.in);

    /* ChangeTreeDemo methods: */
        /**
     * utility method that waits for a user to type text into Std Input and then press enter
     * @return the string entered by the user
     */
    protected static String getUserInput()
    {
        return in.nextLine();
    }

    /**
     * utility method that waits for a user to type text into Std Input and then press enter
     * @return the string entered by the user
     */
    protected static String getUserInput(String out)
    {
        System.out.println(out);
        return in.nextLine();
    }
    /**
     * Creates a full tree of the given size, 
     * the array has null in position 0, followed by size elements  
     * Fills the tree with random 2-digit values from 10 to 90 
     * 
     * @param   size    the size of the heap, which is 1 less than the length
     * 
     * @return  an array of length size+1, holding the tree starting at index 1
     */
    public static Comparable [] getRandom (int size){
        Comparable [] tree = new Comparable [size + 1];
        for (int i=1; i < tree.length; i++)
        {   // [0,1)-> [0, 81)-> [0, 80] -> [10, 90]
            int ran = (int)(Math.random() * 81) + 10;
            tree[i] = ran;
        }
        return tree;
    }

    /**
     * Generates an array of random full trees of various sizes
     * @see getRandom
     */
    public static Comparable [][] getRandomTrees (){
        Comparable[][] trees = {getRandom(3), getRandom(6), getRandom(9)
            , getRandom(11), getRandom(12)} ;
        return trees;
    }

    /**
     * Shows an array tree with the heap index as the value 
     */
    public static void demoIndexTree(int size)
    {
        System.out.println ("Index ");
        Comparable[] tree = new Comparable [size + 1]; 

        HeapDisplay display1 = new HeapDisplay("index tree");
        for (int i=1; i < tree.length; i++)
        {
            tree[i] = i;
        }
        display1.displayHeap(tree,size);
    }

    /**
     * Shows a TreeNode tree with the index as the value 
     */
    public static void demoIndexTree()
    {
        System.out.println ("Index ");
        String[] arrTree = null;
        arrTree = new String[] {"one", "two", "four","$","$","five","$","$", "three", "six","$","$", "$"}; 

        TreeDisplay display1 = new TreeDisplay("index tree");
        List <String> listTree = java.util.Arrays.asList(arrTree);
        Iterator<String> iter =  listTree.iterator();
        TreeNode tree = TreeUtil.buildTree(iter);
        display1.displayTree(tree);  
    }

    /**
     * Demonstrates HeapSort for a few random trees
     */
    public static void demoHeapSort()
    {
        System.out.println ("HeapTest :  demonstrate heapSort");
        Comparable[][] trees = getRandomTrees(); 

        HeapDisplay display1 = new HeapDisplay("random tree s");
        HeapDisplay display2 = new HeapDisplay("sorted tree");
        for (Comparable[] t : trees)
        {
            int len = t.length - 1;
            display1.displayHeap(t, len );
            HeapUtils.heapSort(t, len);
            display2.displayHeap(t,len);
            
            getUserInput("Press enter to continue.");
        }
    }

    /**
     * Demonstrates buildHeap for a few random trees
     */
    public static void demoBuildHeap()
    {
        System.out.println ("HeapTest :  demonstrate buildHeap");
        Comparable[][] trees = getRandomTrees(); 

        HeapDisplay display1 = new HeapDisplay("random tree h");
        HeapDisplay display2 = new HeapDisplay("minHeap tree");
        for (Comparable[] t : trees)
        {
            int len = t.length - 1;
            display1.displayHeap(t, len );
            HeapUtils.buildHeap(t, len);
            display2.displayHeap(t,len);

            getUserInput("Press enter to continue.");
        }

    }

    /**
     * inserts test values that show when the new value needs to swim up to various levels
     * and displays after each insert
     */    
     public static void demoInsert()
     {
        // from 10, 20, 30,  // in heap order, does not swim up.  
        // insert 99, also in heap order, does not swim up, 
        // insert 19, swim up part way, 
        // insert 9, swim to top, and starts as the left child of a right child
        Comparable [][] nums = {{10, 20, 30, 99, 19, 9}, 
        // other variations 
            {11, 20, 90, 30, 99, 19, 9},  // 9 is right child of right child 
            {12, 30, 40, 9, 99, 39}, // 9 is left child of left child
            {13, 20, 90, 99, 19, 9},
            };
    
        for (Comparable[] t : nums){
            demoInsert(t);
        }
    }
    /**
     * inserts one at a time from the given numbers 
     * and displays after each insert
     */    
     public static void demoInsert(Comparable [] nums )
     {
        System.out.println ("HeapTest :  demonstrate, insert");
        
        HeapDisplay display1 = new HeapDisplay("original heap");
        HeapDisplay display2 = new HeapDisplay("inserted heap");
        
        Comparable [] tree = new Comparable[nums.length +1]; //index 0 is not used
        int len = 0; 
        display1.displayHeap(tree, len ); //starts empty, add one at a time
        display2.displayHeap(tree, len ); //starts empty, add one at a time

        for (Comparable num: nums){
            display1.displayHeap(tree, len ); // before
            HeapUtils.insert(tree, num, len++);
            display2.displayHeap(tree, len ); //after 
            display2.setTitle(num + " : inserted.");
            getUserInput(num + " : inserted. Press enter to continue.");
        }
        display1=null;
        display2=null;
    }

    /**
     * demonstrates remove and insert for a few random trees 
     */
    public static void demoRemIns()
    {
        System.out.println ("HeapTest :  demonstrate remove, insert");
        Comparable[][] trees = getRandomTrees(); 

        HeapDisplay display1 = new HeapDisplay("random tree");
        HeapDisplay display2 = new HeapDisplay("remove tree");
        HeapDisplay display3 = new HeapDisplay("insert tree");
        for (Comparable[] t : trees)
        {
            int len = t.length - 1;
            HeapUtils.buildHeap(t, len); // need a heap first 
            display1.setTitle ("original heap"); 

            int count = 3;  // a few times for each tree 
            if (count > len) count = len; //don't go past heap size

            for (int i=0; i < count; i++)
            {
                display1.displayHeap(t, len ); //most recent heap 

                int rem = (int) HeapUtils.remove(t, len--);
                //len --;
                display2.displayHeap(t,len);
                display3.displayHeap(null,0);  //keep display3 in sync with display2
                display2.setTitle(rem + " : removed. ");
                getUserInput(rem + " : removed. Press enter to continue.");

                int insr = (rem)/10*10 +10;  //count 10s  
                HeapUtils.insert(t, insr, len++);
                //len ++; 
                display3.displayHeap(t,len);
                display3.setTitle(rem + ": removed "+ insr + " : inserted.");
                getUserInput(insr + " : inserted. Press enter to continue.");

            }
            //display3.displayHeap(null,0); // ready for new tree
            getUserInput("Press enter to continue.");
        }
    }

    /**
     *  Skeleton for HeapTester 
     *
     * @param args arguments from the command line
     * @throws URISyntaxException
     * @throws IOException
     */ 
    public static void main(String [ ] args) throws IOException, URISyntaxException
    {
        /* *
        demoIndexTree(6);
        //demoIndexTree();
        /* */
        System.out.println("Select a test:");
        System.out.println("1 Demonstrate insert.");
        System.out.println("2 Demonstrate build heap.");
        System.out.println("3 Demonstrate remove and insert.");
        System.out.println("4 Demonstrate heap sort.");
        System.out.println("0 Quit");
        
        
        String choice = getUserInput();
        switch (choice){
            case "1" -> demoInsert();
            case "2" -> demoBuildHeap();
            case "3" -> demoRemIns(); 
            case "4" -> demoHeapSort();
            default -> System.out.println("Pick a number 1 to 4");
        }
        /**/
        System.out.println ("fim");  
        // https://www.youtube.com/watch?v=u2dXyAlV6K8
        // https://youtu.be/3cfesU-bUo4?si=lfqTd8fExYbj7Kvo&t=22
        java.awt.Desktop.getDesktop().browse(new java.net.URI("https://www.youtube.com/watch?v=u2dXyAlV6K8"));
    }
}
