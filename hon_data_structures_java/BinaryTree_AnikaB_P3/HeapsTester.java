import java.util.Arrays;

public class HeapsTester {

    public static void main(String[] args) {

        // 1. Test sinkDown
        // ------------------------------------------------------
        // Heap shape:
        //          86
        //       10     20     (min-heap except root)
        Comparable[] s1 = {null, 86, 10, 20};
        System.out.println("TEST sinkDown BEFORE:");
        System.out.println(Arrays.toString(s1));
        HeapUtils.sinkDown(s1, 1, 3);
        System.out.println("AFTER sinkDown:");
        System.out.println(Arrays.toString(s1));


        // 2. Test bubbleUp
        // ------------------------------------------------------
        // Heap shape:
        //          10
        //       5      20     (index 2 is too small)
        Comparable[] b1 = {null, 10, 5, 20};
        System.out.println("\nTEST bubbleUp BEFORE:");
        System.out.println(Arrays.toString(b1));
        HeapUtils.bubbleUp(b1, 2);
        System.out.println("AFTER bubbleUp:");
        System.out.println(Arrays.toString(b1));


        // 3. Test remove
        // ------------------------------------------------------
        // Heap shape:
        //            10
        //        30        20
        //     40
        Comparable[] r1 = {null, 10, 30, 20, 40};
        int rSize = 4;

        System.out.println("\nTEST remove BEFORE:");
        System.out.println(Arrays.toString(r1));
        Comparable removed = HeapUtils.remove(r1, rSize);
        System.out.println("Removed root: " + removed);
        System.out.println("AFTER remove:");
        System.out.println(Arrays.toString(r1));


        // 4. Test insert after remove
        // ------------------------------------------------------
        // Start with:
        //      20
        //   30    40
        // 50 60 70
        // Insert 5
        Comparable[] r2 = {null, 20, 30, 40, 50, 60, 70};
        int r2size = 6;  // this must match the number of active heap elements

        System.out.println("\nTEST insert BEFORE:");
        System.out.println(Arrays.toString(r2));
        HeapUtils.insert(r2, 5, r2size);
        System.out.println("AFTER insert 5:");
        System.out.println(Arrays.toString(r2));


        // 5. Test buildHeap
        Comparable[] bh = {null, 42, 11, 90, 3, 14, 55};
        System.out.println("\nTEST buildHeap BEFORE:");
        System.out.println(Arrays.toString(bh));
        HeapUtils.buildHeap(bh, 6);
        System.out.println("AFTER buildHeap:");
        System.out.println(Arrays.toString(bh));


        // 6. Random Array + Test heapSort
        int heapSize = 11;
        Comparable[] randomArr = new Comparable[heapSize + 1];
        randomArr[0] = null; // unused

        for (int i = 1; i <= heapSize; i++) {
            randomArr[i] = (int)(Math.random() * 100) + 1;
        }

        System.out.println("\nRandom array BEFORE heapSort:");
        System.out.println(Arrays.toString(randomArr));

        HeapUtils.heapSort(randomArr, heapSize);

        System.out.println("AFTER heapSort:");
        System.out.println(Arrays.toString(randomArr));
    }
}
