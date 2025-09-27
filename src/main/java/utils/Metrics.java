package utils;

public class Metrics {
    public long comparisons = 0;
    public long swaps = 0;
    public int maxDepth = 0;
    private int currentDepth = 0;

    public void enterRecursion() {
        currentDepth++;
        if (currentDepth > maxDepth) maxDepth = currentDepth;
    }

    public void exitRecursion() {
        currentDepth--;
    }

    public void compare() { comparisons++; }
    public void swap() { swaps++; }
}
