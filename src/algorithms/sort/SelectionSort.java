package algorithms.sort;

import data_structures.Arrays;

public class SelectionSort {
    static void main() {
        int[] unsortedArray = Arrays.intArray;
        IO.println(java.util.Arrays.toString(unsortedArray));
        long startTime = System.currentTimeMillis();
        selectionSort(unsortedArray);
        long endTime = System.currentTimeMillis();
        IO.println(java.util.Arrays.toString(unsortedArray));
        IO.println("Took " + (endTime - startTime) * 0.001 + "s");
    }

    private static void selectionSort(int[] array) {
        int lastUnsortedIndex = array.length - 1;
        for (; lastUnsortedIndex > 0; lastUnsortedIndex--) {
            int largestIndex = 0;
            // i <= lastUnsortedIndex because you still need to
            // compare it with the largestIndex
            for (int i = 1; i <= lastUnsortedIndex; i++) {
                if (array[largestIndex] < array[i]) {
                    largestIndex = i;
                }
            }
            int temp = array[lastUnsortedIndex];
            array[lastUnsortedIndex] = array[largestIndex];
            array[largestIndex] = temp;
        }
    }
}
