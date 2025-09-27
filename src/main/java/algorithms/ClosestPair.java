package algorithms;

import utils.Metrics;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {
    public static class Point {
        public double x, y;
        public Point(double x, double y) { this.x = x; this.y = y; }
    }

    public static double closestPair(Point[] points, Metrics m) {
        Point[] px = points.clone();
        Point[] py = points.clone();
        Arrays.sort(px, Comparator.comparingDouble(p -> p.x));
        Arrays.sort(py, Comparator.comparingDouble(p -> p.y));
        return closest(px, py, 0, points.length - 1, m);
    }

    private static double closest(Point[] px, Point[] py, int left, int right, Metrics m) {
        m.enterRecursion();

        if (right - left <= 3) {
            double minDist = Double.MAX_VALUE;
            for (int i = left; i <= right; i++) {
                for (int j = i + 1; j <= right; j++) {
                    minDist = Math.min(minDist, dist(px[i], px[j], m));
                }
            }
            m.exitRecursion();
            return minDist;
        }

        final Point midPoint = px[(left + right) / 2];

        // Divide py into left and right arrays
        Point[] pyl = Arrays.stream(py).filter(p -> p.x <= midPoint.x).toArray(Point[]::new);
        Point[] pyr = Arrays.stream(py).filter(p -> p.x > midPoint.x).toArray(Point[]::new);

        double dl = closest(px, pyl, left, (left + right) / 2, m);
        double dr = closest(px, pyr, (left + right) / 2 + 1, right, m);
        double d = Math.min(dl, dr);

        // Check the "strip" around the midline
        double finalD = d;
        Point[] strip = Arrays.stream(py).filter(p -> Math.abs(p.x - midPoint.x) < finalD).toArray(Point[]::new);
        for (int i = 0; i < strip.length; i++) {
            for (int j = i + 1; j < strip.length && (strip[j].y - strip[i].y) < d; j++) {
                d = Math.min(d, dist(strip[i], strip[j], m));
            }
        }

        m.exitRecursion();
        return d;
    }

    private static double dist(Point a, Point b, Metrics m) {
        m.compare(); // count as metric
        double dx = a.x - b.x;
        double dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
