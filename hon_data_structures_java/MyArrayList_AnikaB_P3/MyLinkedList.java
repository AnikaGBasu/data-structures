import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * MyLinkedList<E>
 * Follows the in-class version from the whiteboard exactly:
 * - add(index, obj) calls addFirst / addLast / addAtNode
 * - addFirst, addLast, addAtNode are standalone (no cross-calls)
 * - variable names and order match classroom example
 *
 * @author Anika
 * @version October 2025
 */
public class MyLinkedList<E> implements MyList<E>
{
    private DoubleNode<E> first;
    private DoubleNode<E> last;
    private int size;

    public MyLinkedList()
    {
        first = null;
        last = null;
        size = 0;
    }

    public int size()
    {
        return size;
    }

    public E get(int index)
    {
        checkIndex(index);
        return getNode(index).getValue();
    }

    public E set(int index, E obj)
    {
        checkIndex(index);
        DoubleNode<E> node = getNode(index);
        E old = node.getValue();
        node.setValue(obj);
        return old;
    }

    // ===========================================================
    // ADD METHODS (matches classroom whiteboard)
    // ===========================================================

    public void add(int index, E obj)
    {
        if (index < 0 || index > size)
        {
            throw new IndexOutOfBoundsException("Index: " + index);
        }

        if (index == 0)
        {
            addFirst(obj);
        }
        else if (index == size)
        {
            addLast(obj);
        }
        else
        {
            DoubleNode<E> n = getNode(index);
            addAtNode(n, obj);
        }
    }

    /**
     * Converts the values into a String
     * 
     * @return a string of the values separated by commas
     */
    public String toString()
    {
        if (size == 0)
        {
            return "[]";
        }

        String s = "[";
        DoubleNode<E> node = first;

        while (node.getNext() != null)
        {
            s += "" + node.getValue() + ", ";
            node = node.getNext();
        }

        return s + last.getValue() + "]";
    }

    public void addFirst(E obj)
    {
        DoubleNode<E> n = new DoubleNode<E>(obj);

        if (size == 0)
        {
            first = last = n;
        }
        else
        {
            n.setNext(first);
            first.setPrevious(n);
            first = n;
        }

        size++;
    }

    public void addLast(E obj)
    {
        DoubleNode<E> n = new DoubleNode<E>(obj);

        if (size == 0)
        {
            first = last = n;
        }
        else
        {
            last.setNext(n);
            n.setPrevious(last);
            last = n;
        }

        size++;
    }

    private void addAtNode(DoubleNode<E> node, E obj)
    {
        DoubleNode<E> newN = new DoubleNode<E>(obj);

        newN.setNext(node);
        newN.setPrevious(node.getPrevious());

        node.getPrevious().setNext(newN);
        node.setPrevious(newN);

        size++;
    }

    @Override
    public boolean add(E obj)
    {
        addLast(obj);
        return true;
    }

    public E removeFirst()
    {
        if (size == 0)
        {
            throw new NoSuchElementException();
        }

        E val = first.getValue();
        first = first.getNext();

        if (first != null)
        {
            first.setPrevious(null);
        }
        else
        {
            last = null;
        }

        size--;
        return val;
    }

    public E removeLast()
    {
        if (size == 0)
        {
            throw new NoSuchElementException();
        }

        E val = last.getValue();
        last = last.getPrevious();

        if (last != null)
        {
            last.setNext(null);
        }
        else
        {
            first = null;
        }

        size--;
        return val;
    }

    public E remove(int index)
    {
        checkIndex(index);
        DoubleNode<E> n = getNode(index);
        return removeAtNode(n);
    }

    private E removeAtNode(DoubleNode<E> doomed)
    {
        E val = doomed.getValue();

        // Case 1: removing the first node
        if (doomed == first)
        {
            first = doomed.getNext();
            if (first != null)
            {
                first.setPrevious(null);
            }
            else
            {
                last = null; // list is now empty
            }
        }
        // Case 2: removing the last node
        else if (doomed == last)
        {
            last = doomed.getPrevious();
            if (last != null)
            {
                last.setNext(null);
            }
            else
            {
                first = null; // list is now empty
            }
        }
        // Case 3: removing a middle node
        else
        {
            doomed.getPrevious().setNext(doomed.getNext());
            doomed.getNext().setPrevious(doomed.getPrevious());
        }

        size--;
        return val;
    }

    private DoubleNode<E> getNode(int index)
    {
        if (index < size / 2)
        {
            DoubleNode<E> cur = first;
            for (int i = 0; i < index; i++)
            {
                cur = cur.getNext();
            }
            return cur;
        }
        else
        {
            DoubleNode<E> cur = last;
            for (int i = size - 1; i > index; i--)
            {
                cur = cur.getPrevious();
            }
            return cur;
        }
    }

    private void checkIndex(int index)
    {
        if (index < 0 || index >= size)
        {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
    }

    /**
     * Creates a new interator
     * 
     * @return a new iterator
     */
    public MyIterator<E> iterator()
    {
        return new MyLinkedListIterator();
    }

    /**
     * Creates a new listIterator
     * 
     * @return a new listIterator
     */
    public MyListIterator<E> listIterator()
    {
        return new MyLinkedListListIterator();
    }

    /**
     * Methods for a LinkedList iterator
     * 
     * @author Anika Basu
     * @version October 12, 2025
     */
    private class MyLinkedListIterator implements MyIterator<E>
    {
        private int nextIndex;

        /**
         * Constructor for MyLinkedListIterator that defaults the nextIndex to 0
         */
        public MyLinkedListIterator()
        {
            nextIndex = 0;
        }

        /**
         * Checks to see if there is a next value in the LinkedList
         * 
         * @return true if has a next value; false if otherwise
         */
        public boolean hasNext()
        {
            return nextIndex < size();
        }

        /**
         * Retrieves the next value in the LinkedList and moves the index to the right by one
         * 
         * @return the value at the next index
         */
        public E next()
        {
            if (!hasNext())
            {
                throw new NoSuchElementException("no next :(");
            }

            E val = get(nextIndex);
            nextIndex++;

            return val;
        }

        /**
         * Removes the node at nextIndex
         */
        public void remove()
        {
            if (nextIndex == 0)
            {
                throw new IllegalStateException("call next() first");
            }

            MyLinkedList.this.remove(nextIndex - 1);
            nextIndex--;
        }
    }

    /**
     * Methods for LinkedListListIterator
     * 
     * @author Anika Basu
     * @version October 12, 2025
     */
    private class MyLinkedListListIterator extends MyLinkedListIterator implements MyListIterator<E>
    {
        /**
         * Adds to the LinkedList at the nextIndex
         */
        public void add(E obj)
        {
            MyLinkedList.this.add(super.nextIndex, obj);
            super.nextIndex++;
        }

        /**
         * Sets the nextIndex to the given obj
         * 
         * @param obj the object to be set at nextIndex
         */
        public void set(E obj)
        {
            if (super.nextIndex == 0)
            {
                throw new IllegalStateException("call next() first");
            }

            MyLinkedList.this.set(super.nextIndex - 1, obj);
        }
    }
}
