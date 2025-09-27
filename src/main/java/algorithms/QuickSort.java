package algorithms;

import utils.Metrics;
import utils.ArrayUtils;

public class QuickSort {
    private static final int CUTOFF = 16;

    public static void sort(int[] arr, Metrics m) {
        ArrayUtils.shuffle(arr); // randomized pivot
        quicksort(arr, 0, arr.length - 1, m);
    }

    private static void quicksort(int[] arr, int low, int high, Metrics m) {
        if (high <= low) return;
        m.enterRecursion();
        if (high - low + 1 <= CUTOFF) {
            insertionSort(arr, low, high, m);
            m.exitRecursion();
            return;
        }
        int pivotIndex = partition(arr, low, high, m);
        // recurse smaller first to limit stack depth
        if (pivotIndex - low < high - pivotIndex) {
            quicksort(arr, low, pivotIndex - 1, m);
            quicksort(arr, pivotIndex + 1, high, m);
        } else {
            quicksort(arr, pivotIndex + 1, high, m);
            quicksort(arr, low, pivotIndex - 1, m);
        }
        m.exitRecursion();
    }

    private static int partition(int[] arr, int low, int high, Metrics m) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            m.compare();
            if (arr[j] <= pivot) {
                i++;
                ArrayUtils.swap(arr, i, j);
                m.swap();
            }
        }
        ArrayUtils.swap(arr, i + 1, high);
        m.swap();
        return i + 1;
    }

    private static void insertionSort(int[] arr, int low, int high, Metrics m) {
        for (int i = low + 1; i <= high; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= low) {
                m.compare();
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    m.swap();
                    j--;
                } else break;
            }
            arr[j + 1] = key;
        }
    }
}
