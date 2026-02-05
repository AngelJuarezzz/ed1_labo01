package ed.lab;

import java.util.Random;

public class Main {

    private static final ArrayGenerator<String> sortedArrayGenerator = length -> {
        String[] array = new String[length];
        for (int i = 0; i < length; i++) {
            array[i] = String.valueOf(i);
        }
        return array;
    };

    private static final ArrayGenerator<String> invertedArrayGenerator = length -> {
        String[] array = new String[length];
        for (int i = 0; i < length; i++) {
            array[i] = String.valueOf(length - 1 - i);
        }
        return array;
    };

    private static final ArrayGenerator<String> randomArrayGenerator = length -> {
        Random random = new Random();
        String[] array = new String[length];
        for (int i = 0; i < length; i++) {
            array[i] = String.valueOf(random.nextInt(length));
        }
        return array;
    };

    private static final QuickSort<String> highPivotQuickSort = array -> {
        quickSortHigh(array, 0, array.length - 1);
    };

    private static final QuickSort<String> lowPivotQuickSort = array -> {
        quickSortLow(array, 0, array.length - 1);
    };

    private static final QuickSort<String> randomPivotQuickSort = array -> {
        quickSortRandom(array, 0, array.length - 1);
    };

    public static QuickSort<String> getHighPivotQuickSort() {
        return highPivotQuickSort;
    }

    public static QuickSort<String> getLowPivotQuickSort() {
        return lowPivotQuickSort;
    }

    public static QuickSort<String> getRandomPivotQuickSort() {
        return randomPivotQuickSort;
    }

    public static ArrayGenerator<String> getSortedArrayGenerator() {
        return sortedArrayGenerator;
    }

    public static ArrayGenerator<String> getInvertedArrayGenerator() {
        return invertedArrayGenerator;
    }

    public static ArrayGenerator<String> getRandomArrayGenerator() {
        return randomArrayGenerator;
    }

    public static void main(String[] args) {
        final SortingTester<String> tester = new SortingTester<>();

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

    private static void quickSortHigh(String[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionHigh(arr, low, high);
            quickSortHigh(arr, low, pi - 1);
            quickSortHigh(arr, pi + 1, high);
        }
    }

    private static int partitionHigh(String[] arr, int low, int high) {
        String pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].compareTo(pivot) <= 0) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void quickSortLow(String[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionLow(arr, low, high);
            quickSortLow(arr, low, pi - 1);
            quickSortLow(arr, pi + 1, high);
        }
    }

    private static int partitionLow(String[] arr, int low, int high) {
        String pivot = arr[low];
        int i = high + 1;
        for (int j = high; j > low; j--) {
            if (arr[j].compareTo(pivot) >= 0) {
                i--;
                swap(arr, i, j);
            }
        }
        swap(arr, i - 1, low);
        return i - 1;
    }

    private static void quickSortRandom(String[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionRandom(arr, low, high);
            quickSortRandom(arr, low, pi - 1);
            quickSortRandom(arr, pi + 1, high);
        }
    }

    private static int partitionRandom(String[] arr, int low, int high) {
        int pivotIndex = new Random().nextInt(high - low + 1) + low;
        swap(arr, pivotIndex, high);
        return partitionHigh(arr, low, high);
    }

    private static void swap(String[] arr, int i, int j) {
        String temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
