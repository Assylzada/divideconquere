package algorithms;

import org.junit.jupiter.api.Test;
import utils.Metrics;

import static org.junit.jupiter.api.Assertions.*;

public class MergeSortTest {

    @Test
    void testRandomArray() {
        int[] arr = {5, 2, 9, 1, 6};
        Metrics m = new Metrics();
        MergeSort.sort(arr, m);
        assertArrayEquals(new int[]{1,2,5,6,9}, arr);
    }

    @Test
    void testSortedArray() {
        int[] arr = {1, 2, 3, 4, 5};
        Metrics m = new Metrics();
        MergeSort.sort(arr, m);
        assertArrayEquals(new int[]{1,2,3,4,5}, arr);
    }

    @Test
    void testDuplicates() {
        int[] arr = {3, 1, 2, 3, 1};
        Metrics m = new Metrics();
        MergeSort.sort(arr, m);
        assertArrayEquals(new int[]{1,1,2,3,3}, arr);
    }
}
