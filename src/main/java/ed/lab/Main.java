package ed.lab;

import java.util.Random;

public class Main {

    private static final ArrayGenerator<Integer> sortedArrayGenerator = length -> {
        Integer[] array = new Integer[length];
        for (int i = 0; i < length; i++) {
            array[i] = i;
        }
        return array;
    };

    private static final ArrayGenerator<Integer> invertedArrayGenerator = length -> {
        Integer[] array = new Integer[length];
        for (int i = 0; i < length; i++) {
            array[i] = length - 1 - i;
        }
        return array;
    };

    private static final ArrayGenerator<Integer> randomArrayGenerator = length -> {
        Random random = new Random();
        Integer[] array = new Integer[length];
        for (int i = 0; i < length; i++) {
            array[i] = random.nextInt(length);
        }
        return array;
    };

    private static final QuickSort<Integer> highPivotQuickSort = array -> {
        quickSortHigh(array, 0, array.length - 1);
    };

    private static final QuickSort<Integer> lowPivotQuickSort = array -> {
        quickSortLow(array, 0, array.length - 1);
    };

    private static final QuickSort<Integer> randomPivotQuickSort = array -> {
        quickSortRandom(array, 0, array.length - 1);
    };

    public static QuickSort<Integer> getHighPivotQuickSort() {
        return highPivotQuickSort;
    }

    public static QuickSort<Integer> getLowPivotQuickSort() {
        return lowPivotQuickSort;
    }

    public static QuickSort<Integer> getRandomPivotQuickSort() {
        return randomPivotQuickSort;
    }

    public static ArrayGenerator<Integer> getSortedArrayGenerator() {
        return sortedArrayGenerator;
    }

    public static ArrayGenerator<Integer> getInvertedArrayGenerator() {
        return invertedArrayGenerator;
    }

    public static ArrayGenerator<Integer> getRandomArrayGenerator() {
        return randomArrayGenerator;
    }

    public static void main(String[] args) {
        final SortingTester<Integer> tester = new SortingTester<>();

        tester.testSorting(sortedArrayGenerator, highPivotQuickSort);
        tester.testSorting(sortedArrayGenerator, lowPivotQuickSort);
        tester.testSorting(sortedArrayGenerator, randomPivotQuickSort);

        tester.testSorting(invertedArrayGenerator, highPivotQuickSort);
        tester.testSorting(invertedArrayGenerator, lowPivotQuickSort);
        tester.testSorting(invertedArrayGenerator, randomPivotQuickSort);

        tester.testSorting(randomArrayGenerator, highPivotQuickSort);
        tester.testSorting(randomArrayGenerator, lowPivotQuickSort);
        tester.testSorting(randomArrayGenerator, randomPivotQuickSort);
    }

    private static void quickSortHigh(Integer[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionHigh(arr, low, high);
            quickSortHigh(arr, low, pi - 1);
            quickSortHigh(arr, pi + 1, high);
        }
    }

    private static int partitionHigh(Integer[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void quickSortLow(Integer[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionLow(arr, low, high);
            quickSortLow(arr, low, pi - 1);
            quickSortLow(arr, pi + 1, high);
        }
    }

    private static int partitionLow(Integer[] arr, int low, int high) {
        int pivot = arr[low];
        int i = high + 1;
        for (int j = high; j > low; j--) {
            if (arr[j] >= pivot) {
                i--;
                swap(arr, i, j);
            }
        }
        swap(arr, i - 1, low);
        return i - 1;
    }

    private static void quickSortRandom(Integer[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionRandom(arr, low, high);
            quickSortRandom(arr, low, pi - 1);
            quickSortRandom(arr, pi + 1, high);
        }
    }

    private static int partitionRandom(Integer[] arr, int low, int high) {
        int pivotIndex = new Random().nextInt(high - low + 1) + low;
        swap(arr, pivotIndex, high);
        return partitionHigh(arr, low, high);
    }

    private static void swap(Integer[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
