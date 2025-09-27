package algorithms;

import utils.Metrics;
import utils.ArrayUtils;

public class MergeSort {
    private static final int CUTOFF = 16;

    public static void sort(int[] arr, Metrics m) {
        int[] buffer = new int[arr.length];
        mergesort(arr, buffer, 0, arr.length - 1, m);
    }

    private static void mergesort(int[] arr, int[] buffer, int left, int right, Metrics m) {
        m.enterRecursion();
        if (right - left + 1 <= CUTOFF) {
            insertionSort(arr, left, right, m);
            m.exitRecursion();
            return;
        }
        int mid = (left + right) / 2;
        mergesort(arr, buffer, left, mid, m);
        mergesort(arr, buffer, mid + 1, right, m);
        merge(arr, buffer, left, mid, right, m);
        m.exitRecursion();
    }

    private static void merge(int[] arr, int[] buffer, int left, int mid, int right, Metrics m) {
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            m.compare();
            if (arr[i] <= arr[j]) buffer[k++] = arr[i++];
            else buffer[k++] = arr[j++];
        }
        while (i <= mid) buffer[k++] = arr[i++];
        while (j <= right) buffer[k++] = arr[j++];
        for (k = left; k <= right; k++) arr[k] = buffer[k];
    }

    private static void insertionSort(int[] arr, int left, int right, Metrics m) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= left) {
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
