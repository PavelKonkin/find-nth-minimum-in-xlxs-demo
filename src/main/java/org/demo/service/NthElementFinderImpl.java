package org.demo.service;

import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Random;

@Service
public class NthElementFinderImpl implements NthElementFinder {

    private static final Random RAND = new Random();
    public int findNthMinimum(List<Integer> numbers, int n) {
        if (n < 1 || n > numbers.size()) {
            throw new IllegalArgumentException("N выходит за пределы списка");
        }
        return quickSelect(numbers, 0, numbers.size() - 1, n - 1);
    }

    private static int quickSelect(List<Integer> list, int left, int right, int k) {
        if (left == right) {
            return list.get(left);
        }

        int pivotIndex = left + RAND.nextInt(right - left + 1);
        pivotIndex = partition(list, left, right, pivotIndex);

        if (k == pivotIndex) {
            return list.get(k);
        } else if (k < pivotIndex) {
            return quickSelect(list, left, pivotIndex - 1, k);
        } else {
            return quickSelect(list, pivotIndex + 1, right, k);
        }
    }

    private static int partition(List<Integer> list, int left, int right, int pivotIndex) {
        int pivotValue = list.get(pivotIndex);
        Collections.swap(list, pivotIndex, right);
        int storeIndex = left;

        for (int i = left; i < right; i++) {
            if (list.get(i) < pivotValue) {
                Collections.swap(list, storeIndex, i);
                storeIndex++;
            }
        }

        Collections.swap(list, right, storeIndex);
        return storeIndex;
    }
}
