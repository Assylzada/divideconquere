package algorithms;

import org.junit.jupiter.api.Test;
import utils.Metrics;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class DeterministicSelectTest {

    @Test
    void testSelectMedian() {
        int[] arr = {5, 2, 9, 1, 6};
        Metrics m = new Metrics();
        int median = DeterministicSelect.select(arr.clone(), arr.length/2, m);
        Arrays.sort(arr);
        assertEquals(arr[arr.length/2], median);
    }

    @Test
    void testSelectAllPositions() {
        int[] arr = {3,1,4,2,5};
        Metrics m = new Metrics();
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        for (int k = 0; k < arr.length; k++) {
            int val = DeterministicSelect.select(arr.clone(), k, m);
            assertEquals(sorted[k], val);
        }
    }

    @Test
    void testDuplicates() {
        int[] arr = {3,1,3,2,1};
        Metrics m = new Metrics();
        int median = DeterministicSelect.select(arr.clone(), arr.length/2, m);
        Arrays.sort(arr);
        assertEquals(arr[arr.length/2], median);
    }
}
