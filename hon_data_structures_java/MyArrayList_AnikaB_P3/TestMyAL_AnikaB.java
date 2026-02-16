/**
 * Demonstrates execution of each and every method within MyArrayList.  
 * 
 * @author Marina Peregrino  
 * @version 12 19, 2019     
 *          Created Skeleton to outline some basic tests for students to create.  
 * 
 * @author Anika Basu
 * @version October 2025
 */
public class TestMyAL_AnikaB
{

    /**
     * Tests each of the methods for the MyArrayList: 
     * 
     * toString
     * size()
     * add(n)
     * add(i, n)
     * 
     * remove
     * set
     * get
     * 
     */
    public static void main(String[] args)
    {
        /*
         * Things to consider:
         * What would be different for a Linked List?  
         */

        String studentName = "Anika Basu"; // Insert your name here.  
        System.out.println("Tests MyAL for " + studentName);

        // Test that MyArrayList implements the interface

        /**
         * test1:  Tests for each of the following: 
         * add(i, n) to an empty list,
         * add(i, n) to an existing list,
         * size,
         * toString 
         */
        boolean test1 = true;
        if (!test1)
        {
            System.out.println("Skipping Test #1");
        }
        else
        {
            System.out.println("#1 Testing: add at last index");
            MyList<Integer> nums1 = new MyArrayList<Integer>();

            for (int i = 0; i < 5; i++)
            {
                /**
                 * use add(i, number)
                 * print the resulting list after each pass
                 */
                System.out.println("" + nums1 + ", size: " + nums1.size());

                nums1.add(i, i);
                System.out.println("" + nums1 + ", size: " + nums1.size());
            }
            nums1 = null;   // release unused data 
        }

        //////////////////////////////////////////////////////////////////////

        /**
         * test2:  Tests for each of the following: 
         * add(n) to an empty list,
         * add(n) to an existing list,
         * size,
         * toString 
         */
        MyList<Integer> nums2 = new MyArrayList<Integer>();  // nums2 is also used for test 3
        boolean test2 = true;
        if (!test2)
        {
            System.out.println("Skipping Test #2");
        }
        else
        {
            System.out.println("#2 Testing: add (appending)");
            for (int i = 0; i < 5; i++)
            {
                /**
                 * use add(number)
                 * print the resulting list after each pass
                 */
                System.out.println("" + nums2 + ", size: ");

                nums2.add(i);
                System.out.println("" + nums2 + ", size: " + nums2.size());
            }
        }

        /**
         * test3:  Tests for each of the following: 
         * iterator,
         * hasNext,
         * next,
         */
        boolean test3 = true;
        if (!test3)
        {
            System.out.println("Skipping Test #3");
        }
        else
        {
            System.out.println("#3 Testing: iterator:  ");

            System.out.println("List:\n" + nums2);
            MyArrayList<String> myAl = new MyArrayList<String>();
            for (int num : nums2) // for-each uses iterator 
            {
                myAl.add("Value: " + num); 
            }
            System.out.println(myAl);

            // Test iterator more explicitly:
            /*
             * get an iterator 
             * loop through and get values from the iterator 
             * append the values to a String 
             */
            String s = "";
            MyIterator<Integer> it = nums2.iterator();
            while (it.hasNext())
            {
                int val = it.next();
                s += val + ", ";
            }
            System.out.println("Values from iterator: " + s);
        }

        nums2 = null;  // release unused data 

        //////////////////////////////////////////////////////////////////////

        /**
         * Previous tests were Integer list subsequent tests are String list
         * 
         * Write tests for the methods 
         * append,              
         * insert, 
         * remove, 
         * set, 
         * get
         * 
         * from begin, middle and end of list
         * 
         */
        MyArrayList<String> list = new MyArrayList<String>();

        /**
         * test4:  Tests for each of the following: 
         */
        boolean test4 = true;
        if (!test4)
        {
            System.out.println("Skipping Test #4");
        }
        else
        {
            System.out.println("\n Other tests:");
            // minimal fill-ins for append/insert/get/set/remove at begin/middle/end

            // append a few
            list.add("A");
            list.add("B");
            list.add("C");
            System.out.println("After append: " + list);

            // insert at begin, middle, end
            list.add(0, "BEGIN");
            list.add(list.size(), "END");
            int mid = list.size() / 2;
            list.add(mid, "MIDDLE");
            System.out.println("After inserts: " + list);

            // get begin/middle/end
            System.out.println("get begin: " + list.get(0));
            System.out.println("get middle: " + list.get(mid));
            System.out.println("get end: " + list.get(list.size() - 1));

            // set begin/middle/end
            list.set(0, "beginSet");
            list.set(mid, "middleSet");
            list.set(list.size() - 1, "endSet");
            System.out.println("After sets: " + list);

            // remove begin/middle/end
            list.remove(0);
            list.remove(list.size() / 2);
            list.remove(list.size() - 1);
            System.out.println("After removes: " + list);
        }

        /**
         * test5:  Tests for each of the following: 
         */
        boolean test5 = true;
        if (!test5)
        {
            System.out.println("Skipping Test #5");
        }
        else
        {
            System.out.println("\n More tests:");
            // minimal quick sanity: add at index 0 then remove
            MyArrayList<Integer> quick = new MyArrayList<Integer>();
            quick.add(1);
            quick.add(0, 0);
            quick.remove(1);
            System.out.println("Quick list: " + quick);
        }

        /**
         * test6:  Tests exception for index out of bounds 
         * tests each of the methods that use index, 
         * add, remove, set, get
         * Tests when underlying array does have such an index and when it does not.   
         */
        boolean test6 = true;
        if (!test6)
        {
            System.out.println("Skipping Test #6");
        }
        else
        {
            System.out.println("\n Test index out of bounds exception:");

            // empty-list cases
            try
            {
                MyArrayList<Integer> empty = new MyArrayList<Integer>();
                empty.add(1, 10);
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("add(1,10): " + e);
                System.out.println("");
            }

            try
            {
                MyArrayList<Integer> empty = new MyArrayList<Integer>();
                empty.remove(0);
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("remove(0): " + e);
                System.out.println("");
            }

            try
            {
                MyArrayList<Integer> empty = new MyArrayList<Integer>();
                empty.set(0, 10);
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("set(0,10): " + e);
                System.out.println("");
            }

            try
            {
                MyArrayList<Integer> empty = new MyArrayList<Integer>();
                empty.get(0);
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("get(0): " + e);
                System.out.println("");
            }

            // valid indices (should not throw)
            MyArrayList<Integer> valid = new MyArrayList<Integer>();
            for (int i = 0; i < 3; i++)
            {
                valid.add(i);
            }
            System.out.println("Testing with valid indices:");
            try
            {
                valid.add(3, 99);
                System.out.println("add(3,99): OK");
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("Unexpected exception for add: " + e);
                System.out.println("");
            }

            try
            {
                valid.set(1, 88);
                System.out.println("set(1,88): OK");
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("Unexpected exception for set: " + e);
                System.out.println("");
            }

            try
            {
                valid.get(2);
                System.out.println("get(2): OK");
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("Unexpected exception for get: " + e);
                System.out.println("");
            }

            try
            {
                valid.remove(0);
                System.out.println("remove(0): OK");
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("Unexpected exception for remove: " + e);
                System.out.println("");
            }

            // invalid indices (too large or negative)
            System.out.println("\nTesting with invalid indices:");
            try
            {
                valid.add(100, 1);
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("add(100,1): " + e);
                System.out.println("");
            }

            try
            {
                valid.get(-1);
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("get(-1): " + e);
                System.out.println("");
            }

            try
            {
                valid.set(10, 5);
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("set(10,5): " + e);
                System.out.println("");
            }

            try
            {
                valid.remove(99);
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("remove(99): " + e);
                System.out.println("");
            }

            // additional test: print list, capacity, size, and try to add invalid index when capacity exists
            System.out.println("\nTesting add when capacity exists but index is invalid:");
            System.out.println("Current list: " + valid);
            System.out.println("Current size: " + valid.size());
            System.out.println("Current capacity: " + valid.getCapacity());
            try
            {
                int badIndex = valid.size() + 1; // within capacity but invalid index
                valid.add(badIndex, 777);
            }
            catch (IndexOutOfBoundsException e)
            {
                System.out.println("add(size+1,777): " + e);
                System.out.println("");
            }
        }
    }
}
