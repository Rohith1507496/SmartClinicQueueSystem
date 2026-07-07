// FILE: src/main/java/com/clinic/queue/dsa/SortUtil.java
package com.clinic.queue.dsa;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class SortUtil {

    private SortUtil() {
    }

    public static <T> List<T> mergeSort(List<T> input, Comparator<T> comparator) {
        if (input.size() <= 1) {
            return new ArrayList<>(input);
        }
        int mid = input.size() / 2;
        List<T> left = mergeSort(input.subList(0, mid), comparator);
        List<T> right = mergeSort(input.subList(mid, input.size()), comparator);
        return merge(left, right, comparator);
    }

    private static <T> List<T> merge(List<T> left, List<T> right, Comparator<T> comparator) {
        List<T> merged = new ArrayList<>(left.size() + right.size());
        int i = 0, j = 0;
        while (i < left.size() && j < right.size()) {
            if (comparator.compare(left.get(i), right.get(j)) <= 0) {
                merged.add(left.get(i++));
            } else {
                merged.add(right.get(j++));
            }
        }
        while (i < left.size()) {
            merged.add(left.get(i++));
        }
        while (j < right.size()) {
            merged.add(right.get(j++));
        }
        return merged;
    }
}