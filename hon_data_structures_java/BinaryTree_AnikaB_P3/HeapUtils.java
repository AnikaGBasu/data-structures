/**
 * Utility class providing static helper methods for working with
 * min-heaps implemented using 1-indexed arrays. This class includes
 * core heap operations such as insertion, removal, heap construction,
 * and in-place heap sort.
 *
 * @author Anika Basu
 * @version December 7, 2025
 */
public class HeapUtils {

    /**
     * Swaps two elements in the heap array.
     *
     * @param heap   the heap array
     * @param first  index of the first element
     * @param second index of the second element
     *
     * Time Complexity: O(1)
     */
    private static void swap(Comparable[] heap, int first, int second) {
        Comparable temp = heap[first];
        heap[first] = heap[second];
        heap[second] = temp;
    }

    /**
     * Restores the min-heap property by sinking the element at the given index
     * down the heap until it is in the correct position.
     *
     * @param heap     the heap array (1-indexed)
     * @param index    the index of the element to sink
     * @param heapSize the number of elements currently in the heap
     *
     * Time Complexity: O(log n)
     */
    public static void sinkDown(Comparable[] heap, int index, int heapSize) {

        // No left child -> index is a leaf -> stop
        if (index * 2 > heapSize) {
            return;
        }

        // Assume left child is the smallest
        int minIndex = index * 2;

        // Check if right child exists
        if (minIndex + 1 <= heapSize) {
            // If right child is smaller than left child, use right
            if (heap[minIndex].compareTo(heap[minIndex + 1]) > 0) {
                minIndex = minIndex + 1;
            }
        }

        // If the smallest child is smaller than the parent -> swap
        if (heap[minIndex].compareTo(heap[index]) < 0) {
            swap(heap, index, minIndex);

            // Recursively continue sinking down
            sinkDown(heap, minIndex, heapSize);
        }
    }

    /**
     * Restores the min-heap property by bubbling the element at the given index
     * up the heap until it is in the correct position.
     *
     * @param heap  the heap array (1-indexed)
     * @param index the index of the element to bubble up
     *
     * Time Complexity: O(log n)
     */
    public static void bubbleUp(Comparable[] heap, int index) {
        while (index > 1) {
            int parent = index / 2;
            if (heap[index].compareTo(heap[parent]) < 0) {
                swap(heap, index, parent);
                index = parent;
            } else {
                return;
            }
        }
    }

    /**
     * Heapifies the subtree rooted at the given index.
     *
     * @param heap     the heap array
     * @param index    the root index of the subtree
     * @param heapSize the number of elements in the heap
     *
     * Time Complexity: O(log n)
     */
    public static void heapify(Comparable[] heap, int index, int heapSize) {
        sinkDown(heap, index, heapSize);
    }

    /**
     * Builds a min-heap from an arbitrary array.
     *
     * @param heap     the heap array
     * @param heapSize the number of elements in the array
     *
     * Time Complexity: O(n)
     */
    public static void buildHeap(Comparable[] heap, int heapSize) {
        for (int i = heapSize / 2; i >= 1; i--) {
            heapify(heap, i, heapSize);
        }
    }

    /**
     * Removes and returns the minimum element (root) from the heap.
     *
     * @param heap     the heap array
     * @param heapSize the number of elements currently in the heap
     * @return the removed root element, or null if the heap is empty
     *
     * Time Complexity: O(log n)
     */
    public static Comparable remove(Comparable[] heap, int heapSize) {
        if (heapSize < 1) return null;

        Comparable removed = heap[1];
        heap[1] = heap[heapSize];
        heap[heapSize] = null;

        sinkDown(heap, 1, heapSize - 1);
        return removed;
    }

    /**
     * Inserts a new item into the heap.
     *
     * @param heap     the heap array
     * @param item     the item to insert
     * @param heapSize the number of elements currently in the heap
     *
     * Time Complexity: O(log n)
     */
    public static void insert(Comparable[] heap, Comparable item, int heapSize) {
        heap[heapSize + 1] = item;
        bubbleUp(heap, heapSize + 1);
    }

    /**
     * Sorts the array in ascending order using heap sort (in-place).
     *
     * @param heap     the array to be sorted (1-indexed)
     * @param heapSize the number of elements in the array
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(1)
     */
    public static void heapSort(Comparable[] heap, int heapSize) {
        buildHeap(heap, heapSize);

        for (int i = heapSize; i > 1; i--) {
            swap(heap, 1, i);
            sinkDown(heap, 1, i - 1);
        }
    }
}
