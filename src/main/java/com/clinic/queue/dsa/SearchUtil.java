// FILE: src/main/java/com/clinic/queue/dsa/SearchUtil.java
package com.clinic.queue.dsa;

import java.util.Comparator;
import java.util.List;
import java.util.function.ToLongFunction;

public final class SearchUtil {

    private SearchUtil() {
    }

    public static <T> int binarySearchById(List<T> sortedList, long targetId, ToLongFunction<T> keyExtractor) {
        int lo = 0, hi = sortedList.size() - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            long midVal = keyExtractor.applyAsLong(sortedList.get(mid));
            if (midVal == targetId) {
                return mid;
            } else if (midVal < targetId) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return -1;
    }

    public static <T> int binarySearch(List<T> sortedList, T target, Comparator<T> comparator) {
        int lo = 0, hi = sortedList.size() - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cmp = comparator.compare(sortedList.get(mid), target);
            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return -1;
    }
}