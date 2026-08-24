package stage01.part01.day05;

public class Counter {
    public static final int MAX_COUNT = 3;
    private static int totalCount = 0;

    private int count = 0;

    public void increase() {
        if (count >= MAX_COUNT) {
            throw new IllegalStateException("count cannot exceed " + MAX_COUNT);
        }

        count++;
        totalCount++;
    }

    public int getCount() {
        return count;
    }

    public static int getTotalCount() {
        return totalCount;
    }
}
