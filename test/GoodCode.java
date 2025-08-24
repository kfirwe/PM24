package test;

import java.util.*;

public class GoodCode {

    public static int getNum(List<Point2D> points) {
        Map<String, Integer> pointCountMap = new HashMap<>();

        for (Point2D point : points) {
            String key = point.x + "," + point.y; // Use coordinates as the key
            pointCountMap.put(key, pointCountMap.getOrDefault(key, 0) + 1);
        }

        // Find the maximum frequency of identical points
        int maxCount = 0;
        for (int count : pointCountMap.values()) {
            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }
}
