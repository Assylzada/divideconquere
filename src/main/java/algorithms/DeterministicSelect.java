package algorithms;

import utils.Metrics;
import utils.ArrayUtils;

public class DeterministicSelect {
    public static int select(int[] arr, int k, Metrics m) {
        return select(arr, 0, arr.length - 1, k, m);
    }

    private static int select(int[] arr, int left, int right, int k, Metrics m) {
        m.enterRecursion();
        if (left == right) {
            m.exitRecursion();
            return arr[left];
        }

        int pivot = medianOfMedians(arr, left, right, m);
        int pivotIndex = partition(arr, left, right, pivot, m);
        if (k == pivotIndex) {
            m.exitRecursion();
            return arr[k];
        } else if (k < pivotIndex) {
            int res = select(arr, left, pivotIndex - 1, k, m);
            m.exitRecursion();
            return res;
        } else {
            int res = select(arr, pivotIndex + 1, right, k, m);
            m.exitRecursion();
            return res;
        }
    }

    private static int partition(int[] arr, int left, int right, int pivot, Metrics m) {
        int pivotIndex = left;
        for (int i = left; i <= right; i++) {
            m.compare();
            if (arr[i] == pivot) {
                pivotIndex = i;
                break;
            }
        }
        ArrayUtils.swap(arr, pivotIndex, right);
        m.swap();

        int storeIndex = left;
        for (int i = left; i < right; i++) {
            m.compare();
            if (arr[i] < pivot) {
                ArrayUtils.swap(arr, storeIndex, i);
                m.swap();
                storeIndex++;
            }
        }
        ArrayUtils.swap(arr, storeIndex, right);
        m.swap();
        return storeIndex;
    }

    private static int medianOfMedians(int[] arr, int left, int right, Metrics m) {
        int n = right - left + 1;
        if (n <= 5) {
            insertionSort(arr, left, right, m);
            return arr[left + n / 2];
        }

        int numMedians = 0;
        for (int i = left; i <= right; i += 5) {
            int subRight = Math.min(i + 4, right);
            insertionSort(arr, i, subRight, m);
            ArrayUtils.swap(arr, left + numMedians, i + (subRight - i) / 2);
            numMedians++;
        }
        return select(arr, left, left + numMedians - 1, left + numMedians / 2, m);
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
