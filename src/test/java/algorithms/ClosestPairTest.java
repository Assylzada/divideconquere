package algorithms;

import org.junit.jupiter.api.Test;
import utils.Metrics;

import static org.junit.jupiter.api.Assertions.*;

public class ClosestPairTest {

    @Test
    void testSmallPoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0,0),
                new ClosestPair.Point(1,0),
                new ClosestPair.Point(0,1)
        };
        Metrics m = new Metrics();
        double d = ClosestPair.closestPair(points, m);
        assertEquals(1.0, d, 1e-6);
    }

    @Test
    void testDuplicates() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0,0),
                new ClosestPair.Point(0,0),
                new ClosestPair.Point(1,1)
        };
        Metrics m = new Metrics();
        double d = ClosestPair.closestPair(points, m);
        assertEquals(0.0, d, 1e-6);
    }

    @Test
    void testRandomSmall() {
        ClosestPair.Point[] points = new ClosestPair.Point[5];
        points[0] = new ClosestPair.Point(1,1);
        points[1] = new ClosestPair.Point(4,5);
        points[2] = new ClosestPair.Point(2,2);
        points[3] = new ClosestPair.Point(3,3);
        points[4] = new ClosestPair.Point(0,0);
        Metrics m = new Metrics();
        double d = ClosestPair.closestPair(points, m);
        assertEquals(Math.sqrt(2), d, 1e-6);
    }
}
