/*
 * Some things to consider for this lab:
 * 
 * Use the updated checkstyle.  
 * 
 * Java doesn't let us instantiate an array of type E so some casting will be needed
 * 
 * Some new tags and annotations you may like to use:
 * @param  <E> describes the specific type of data stored in the list.  
 * 
 * When casting carefully, you may not need Java's warning regarding unsafe or unchecked operations 
 * you may like to use the annotation @SuppressWarnings("unchecked")
 * Use this judiciously.  
 * 
 * In Javadocs use the tags either {@code text} or {@literal}.
 * to avoid html interpretations for example {@code 0 <= index <= size}
 * or use {@literal 0 <= index <= size}
 *
 * Skeleton for MyArrayList lab.
 * 
 * @author Anika Basu
 * @version December 19, 2019
 */
public class MyArrayList<E> implements MyList<E> //,  Iterable<E>
{
    private int size;
    private Object[] values;

    public MyArrayList()
    {
        size = 0;
        values = new Object[1];
    }

    /**
     * Returns the number of elements currently in the list.
     *
     * @return the logical size of the list
     */
    public int size()
    {
        return size;
    }

    /*
     * appends obj to end of list; returns true
     */
    public boolean add(E obj)
    throws IndexOutOfBoundsException
    {
        if (size == values.length)
        {
            doubleCapacity();
        }
        values[size++] = obj;
        return true;
    }

    /*
     * precondition
     * {@code 0 <= index <= size}
     * 
     * inserts obj at position index,
     * moving elements at position index and higher
     * to the right (adds 1 to their indices) 
     * and adjusts size
     */
    public void add(int index, E obj)
    {
        if (index < 0 || index > size)
        {
            throw new IndexOutOfBoundsException();
        }
        if (obj == null)
        {
            throw new NullPointerException();
        }
        if (size == values.length)
        {
            doubleCapacity();
        }
        for (int i = size; i > index; i--)
        {
            values[i] = values[i - 1];
        }
        values[index] = obj;
        size++;
    }

    /*
     * postcondition
     * replaces the array with one that is
     * twice as long, and copies all of the
     * old elements into it
     */
    private void doubleCapacity()
    {
        int newLength = values.length * 2;
        Object[] newArr = new Object[newLength];
        for (int i = 0; i < size; i++)
        {
            newArr[i] = values[i];
        }
        values = newArr;
    }

    /*
     * There is a precondition on @param index 
     */
    public E get(int index)
    {
        if (index < 0 || index >= size)
        {
            throw new IndexOutOfBoundsException();
        }
        return (E) values[index];
    }

    /*
     * returns the length of the array
     */
    public int getCapacity()
    {
        return values.length;
    }

    /*
     * removes element from position index, 
     * moving elements at position index + 1 and higher 
     * to the left (subtracts 1 from their indices) 
     * and adjusts size
     * returns the element formerly at the specified position
     */
    /**
     * 
     */
    public E remove(int index)
    {
        if (index < 0 || index >= size)
        {
            throw new IndexOutOfBoundsException();
        }
        E removed = (E) values[index];
        for (int i = index; i < size - 1; i++)
        {
            values[i] = values[i + 1];
        }
        values[size - 1] = null;
        size--;
        return removed;
    }

    /*
     * replaces the element at position index with obj
     * returns the element formerly at the specified position
     */
    /**
     * 
     */
    public E set(int index, E obj)
    {
        if (index < 0 || index >= size)
        {
            throw new IndexOutOfBoundsException();
        }
        E old = (E) values[index];
        values[index] = obj;
        return old;
    }

    /**
     * 
     */
    public MyIterator<E> iterator()
    {
        return new MyArrayListIterator();
    }

    /**
     * 
     */
    public MyListIterator<E> listIterator()
    {
        return new MyArrayList_ListIterator();
    }

    public String toString()
    {
        if (size == 0)
        {
            return "[]";
        }
        String s = "[";
        for (int i = 0; i < size - 1; i++)
        {
            s += values[i] + ", ";
        }
        return s + values[size - 1] + "]";
    }

    /**
     * Inner class implementing a simple Iterator for MyArrayList.
     * 
     * @author Anika Basu
     * @version October 2nd, 2025
     */
    private class MyArrayListIterator implements MyIterator<E>
    {
        // the index of the value that will be returned by next() 
        private int nextIndex;

        public MyArrayListIterator()
        {
            nextIndex = 0;
        }

        public boolean hasNext()
        {
            return nextIndex < size;
        }

        public E next()
        {
            if (!hasNext())
            {
                throw new java.util.NoSuchElementException();
            }
            nextIndex = nextIndex + 1;
            return (E) values[nextIndex - 1];
        }

        /*
         * removes the last element that was returned by next
         */
        public void remove()
        {
            if (nextIndex == 0)
            {
                throw new IllegalStateException();
            }
            MyArrayList.this.remove(nextIndex - 1);
            nextIndex = nextIndex - 1;
        }
    }

    /**
     * List iterator for MyArrayList.
     * Extends MyArrayListIterator to add backwards traversal
     * and modification capabilities as specified in MyListIterator<E>.
     * 
     * @author Anika Basu
     * @version October 11, 2025
     */
    private class MyArrayList_ListIterator extends MyArrayListIterator implements MyListIterator<E>
    {
        /**
         * Constructs a new list iterator starting at the beginning.
         */
        public MyArrayList_ListIterator()
        {
            super();
        }

        /**
         * Returns true if there are more elements when traversing backward.
         *
         * @return true if there is a previous element
         */
        public boolean hasPrevious()
        {
            return super.nextIndex > 0;
        }

        /**
         * Returns the previous element in the list and moves the cursor backward.
         *
         * @return the previous element in the list
         */
        @SuppressWarnings("unchecked")
        public E previous()
        {
            if (!hasPrevious())
            {
                throw new java.util.NoSuchElementException();
            }
            super.nextIndex--;
            return (E) values[super.nextIndex];
        }

        /**
         * Inserts the specified element into the list (immediately before the element 
         * that would be returned by next()).
         *
         * @param obj the element to add
         */
        public void add(E obj)
        {
            MyArrayList.this.add(super.nextIndex, obj);
            super.nextIndex++;
        }

        @Override
        public void remove()
        {
            if (super.nextIndex == 0)
            {
                throw new IllegalStateException();
            }
            // Remove the last element returned by next() or previous()
            MyArrayList.this.remove(super.nextIndex - 1);
            super.nextIndex--;
        }

        /**
         * Replaces the last element returned by next() or previous() with the specified element.
         *
         * @param obj the element to set
         */
        public void set(E obj)
        {
            if (super.nextIndex == 0 || super.nextIndex > size)
            {
                throw new IllegalStateException();
            }       
            MyArrayList.this.set(super.nextIndex - 1, obj);
        }
    }
}