/**
 * TestMyLL_AnikaB.java
 * Tester for MyLinkedList<E>
 * Mirrors the structure of TestMyAL_AnikaB.java and adds
 * linked-list–specific integrity tests.
 *
 * @author Anika Basu
 * @version October 2025
 */
public class TestMyLL_AnikaB
{
    public static void main(String[] args)
    {
        MyLinkedList<String> list = new MyLinkedList<>();

        System.out.println("===== TEST 1: ADD METHODS =====");
        printList(list, "Initial empty list");

        System.out.println("-- add(A) --");
        list.add("A");
        printList(list, "After add(A)");

        System.out.println("-- add(B), add(C) --");
        list.add("B");
        list.add("C");
        printList(list, "After add(B), add(C)");

        System.out.println("-- addFirst(Start) --");
        list.addFirst("Start");
        printList(list, "After addFirst(Start)");

        System.out.println("-- addLast(End) --");
        list.addLast("End");
        printList(list, "After addLast(End)");

        System.out.println("-- add(2, Middle) --");
        list.add(2, "Middle");
        printList(list, "After add(2, Middle)");

        System.out.println("Expected: [Start, A, Middle, B, C, End]");
        System.out.println("Size: " + list.size());
        System.out.println();

        System.out.println("===== TEST 2: GET AND SET =====");
        System.out.println("Get(0): " + list.get(0));
        System.out.println("Get(5): " + list.get(5));
        System.out.println("-- set(1, X) --");
        printList(list, "Before set");
        list.set(1, "X");
        printList(list, "After set(1, X)");
        System.out.println();

        System.out.println("===== TEST 3: REMOVE METHODS =====");
        printList(list, "Before removeFirst");
        System.out.println("removeFirst(): " + list.removeFirst());
        printList(list, "After removeFirst");

        printList(list, "Before removeLast");
        System.out.println("removeLast(): " + list.removeLast());
        printList(list, "After removeLast");

        printList(list, "Before remove(2)");
        System.out.println("remove(2): " + list.remove(2));
        printList(list, "After remove(2)");

        System.out.println("Expected size: 3, Actual: " + list.size());
        System.out.println();

        System.out.println("===== TEST 4: ITERATOR =====");
        MyIterator<String> it = list.iterator();
        System.out.print("Iterating forward: ");
        while (it.hasNext())
        {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        it = list.iterator();
        it.next(); // move to first
        printList(list, "Before iterator.remove()");
        it.remove(); // removes first
        printList(list, "After iterator.remove()");
        System.out.println();

        System.out.println("===== TEST 5: LIST ITERATOR =====");
        MyListIterator<String> lit = list.listIterator();

        printList(list, "Before listIterator.add(Y)");
        lit.add("Y");
        printList(list, "After listIterator.add(Y)");

        printList(list, "Before listIterator.set()");
        while (lit.hasNext())
        {
            String val = lit.next();
            if (val.equals("B"))
            {
                lit.set("Bee");
            }
        }
        printList(list, "After listIterator.set()");
        System.out.println();

        System.out.println("===== TEST 6: EXCEPTION HANDLING =====");
        try
        {
            list.get(-1);
        }
        catch (Exception e)
        {
            System.out.println("Caught expected get(-1) exception: " + e);
        }

        try
        {
            list.remove(99);
        }
        catch (Exception e)
        {
            System.out.println("Caught expected remove(99) exception: " + e);
        }

        try
        {
            MyLinkedList<Integer> emptyList = new MyLinkedList<>();
            emptyList.removeFirst();
        }
        catch (Exception e)
        {
            System.out.println("Caught expected removeFirst() on empty list: " + e);
        }

        System.out.println("\n===== ALL TESTS COMPLETE =====");
    }

    /**
     * Helper method to print list neatly with a label.
     * 
     * @param list  the linked list to print
     * @param label the label describing the list's state
     */
    public static <E> void printList(MyLinkedList<E> list, String label)
    {
        System.out.print(label + " → [");
        for (int i = 0; i < list.size(); i++)
        {
            System.out.print(list.get(i));
            if (i < list.size() - 1)
            {
                System.out.print(", ");
            }
        }
        System.out.println("] (size=" + list.size() + ")");
    }
}
