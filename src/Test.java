
import assignments.datastructures.*;
import assignments.sorting.*;

public class Test {
    public static void main(String[] args) {
        if (!checkAssertions()) {
            System.err.println("""
            ERROR: Some tests rely on assertions. Please run java with the -ea option, e.g.

                java -cp lib/* -ea src/Test.java
            """);
            System.exit(1);
        }

        assert runTests(args);
        System.out.println("All tests have passed without error.");
        System.exit(0);
    }

    private static boolean checkAssertions() {
        try {
            assert false;
        } catch (AssertionError e) {
            return true;
        }
        return false;
    }

    private static boolean runTests(String[] args) {
        // Test sorting algorithms.
        /* Call additional main routines here as you create new sorting algorithms. */
        new BubbleSort<>().main(args);
        new InsertionSort<>().main(args);
        new SelectionSort<>().main(args);
        new QuickSort().main(args);
        new MergeSort().main(args);
        new HeapSort<>().main(args);
        new TreeSort<>().main(args);
        new BucketSort<>().main(args);
        new RadixSort().main(args);
        new ShellSort<>().main(args);
        // Test data structures.
        CircularLinkedList.main(args);
        KeyValuePair.main(args);
        LinkedList.main(args);
        Vector.main(args);
        BinarySearchTree.main(args);
        PriorityDequeuer.main(args);
        PriorityEnqueuer.main(args);
        MinHeap.main(args);
        TreeSet.main(args);
        VectorSet.main(args);
        HashSet.main(args);
        HashMap.main(args);
        /* Call additional main routines as you create new data strutures. */

        return true;
    }
}
