package main;

import algorithms.*;
import algorithms.ClosestPair.Point;
import utils.Metrics;
import utils.ArrayUtils;

public class Runner {
    public static void main(String[] args) {
        int[] sizes = {1000, 5000, 10000, 50000};

        for (int n : sizes) {
            int[] arr = ArrayUtils.randomArray(n, 10000);

            // MergeSort
            Metrics m1 = new Metrics();
            int[] arrCopy1 = arr.clone();
            long start = System.nanoTime();
            MergeSort.sort(arrCopy1, m1);
            long end = System.nanoTime();
            System.out.println(n + ",MergeSort," + m1.comparisons + "," + m1.swaps + "," + m1.maxDepth + "," + (end - start)/1e6);

            // QuickSort
            Metrics m2 = new Metrics();
            int[] arrCopy2 = arr.clone();
            start = System.nanoTime();
            QuickSort.sort(arrCopy2, m2);
            end = System.nanoTime();
            System.out.println(n + ",QuickSort," + m2.comparisons + "," + m2.swaps + "," + m2.maxDepth + "," + (end - start)/1e6);

            // Deterministic Select
            Metrics m3 = new Metrics();
            int k = n / 2;
            int[] arrCopy3 = arr.clone();
            start = System.nanoTime();
            int kth = DeterministicSelect.select(arrCopy3, k, m3);
            end = System.nanoTime();
            System.out.println(n + ",Select," + m3.comparisons + "," + m3.swaps + "," + m3.maxDepth + "," + (end - start)/1e6 + ",kth=" + kth);

            // Closest Pair
            Metrics m4 = new Metrics();
            Point[] points = new Point[n];
            for (int i = 0; i < n; i++) points[i] = new Point(Math.random(), Math.random());
            start = System.nanoTime();
            double d = ClosestPair.closestPair(points, m4);
            end = System.nanoTime();
            System.out.println(n + ",ClosestPair," + m4.comparisons + ",0," + m4.maxDepth + "," + (end - start)/1e6 + ",d=" + d);
        }
    }
        }


