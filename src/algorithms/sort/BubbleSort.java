package algorithms.sort;

import data_structures.Arrays;

public class BubbleSort {

    static void main() {
        int[] unsortedArray = Arrays.intArray;
        int lastUnsortedIndex = unsortedArray.length - 1;

        System.out.println(java.util.Arrays.toString(unsortedArray));

        // from right to left
        for (; lastUnsortedIndex > 0; lastUnsortedIndex--) {
            // from left to right
            for (int i = 0; i < lastUnsortedIndex; i++) {
                swap(unsortedArray, i);
            }
        }

        System.out.println(java.util.Arrays.toString(unsortedArray));
    }

    private static void swap(int[] unsortedArray, int i) {
        int temp;
        if (unsortedArray[i] > unsortedArray[i + 1]) {
            temp = unsortedArray[i];
            unsortedArray[i] = unsortedArray[i + 1];
            unsortedArray[i + 1] = temp;
        }
    }
}
