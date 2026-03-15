import java.util.Random;

public class Sortingtesthub{
/******************** Part 1 ********************
 * Implement TODOs below.
 */

/**
 * Sorts the given array using a O(n2) implementation of Insertion Sort.
 * @param array The array to be sorted.
 */
public static void insertionSort(int[] array) {
    // TODO
    for(int i = 0; i < array.length; i++){
        int key = array[i];
        int j = i - 1;
        while(j>= 0 && array[j] > key){
            array[j + 1] = array[j];
            j = j - 1;
        }
        array[j + 1] = key;
    }
}

/**
 * Sorts the given array using a O(n log n) recursive implementation of Merge Sort.
 * @param array The array to be sorted.
 */
public static void mergeSort(int[] array) {
    // TODO
    if(array.length < 2){
        return;
    }
    int mid = array.length / 2;
    int[] left = new int[mid];
    int[] right = new int[array.length - mid];

    for(int i = 0; i < mid; i++){
        left[i] = array[i];
    }
    for(int i = mid; i < array.length; i++){
        right[i - mid] = array[i];
    }

    mergeSort(left);
    mergeSort(right);

    merge(array, left, right);

}
private static void merge(int[] array, int[] left, int[] right){
    int i = 0, j = 0, k = 0;
    while(i < left.length && j < right.length){
        if(left[i] <= right[j]){
            array[k++] = left[i++];
        } else {
            array[k++] = right[j++];
        }
    }
    while(i < left.length){
        array[k++] = left[i++];
    }
    while(j < right.length){
        array[k++] = right[j++];
    }
}

/**
 * Sorts the given array using a O(n log n) recursive implementation of Merge Sort,
 * but uses Insertion Sort for sub-arrays smaller than the given threshold.
 * @param array The array to be sorted.
 * @param threshold The sub-array size at which to switch to Insertion Sort.
 */
public static void hybridSort(int[] array, int threshold) {
    // TODO

    if(array.length < 2){
        return;
    }

    if(array.length < threshold){
        insertionSort(array);
        return;
    }

    int mid = array.length / 2;
    int[] left = new int[mid];
    int[] right = new int[array.length - mid];

    for(int i = 0; i < mid; i++){
        left[i] = array[i];
    }
    for(int i = mid; i < array.length; i++){
        right[i - mid] = array[i];
    }

    hybridSort(left, threshold);
    hybridSort(right, threshold);

    merge(array, left, right);

}

/**
 * Runs an experimental analysis.
 */
public static void main(String[] args) {
    int size = 50000;
    int trials = 15;
    Random rand = new Random();
    int[] masterArray = new int[size];
    for (int i = 0; i < size; i++) masterArray[i] = rand.nextInt(100000);

    System.out.println("Threshold | Avg Time (ms)");
    System.out.println("-------------------------");

    for (int t = 0; t <= 100; t += 10) {
        long startTime = System.nanoTime();
        for (int i = 0; i < trials; i++) {
            int[] copy = masterArray.clone();
            hybridSort(copy, t);
        }
        long endTime = System.nanoTime();
        double avgTime = ((endTime - startTime) / (double) trials) / 1_000_000.0;
        System.out.printf("%9d | %12.3f\n", t, avgTime);
    }
}

/******************** Part 2 ********************
 * TODO: Paste the output from running main() inside this code comment:
 Threshold | Avg Time (ms)
 -------------------------
 0 |       18.196
 10 |        9.383
 20 |        7.654
 30 |        7.241
 40 |        7.224
 50 |        6.905
 60 |        6.924
 70 |        6.920
 80 |        7.098
 90 |        6.819
 100 |        6.435

 * TODO: Answer this question inside this code comment: What threshold value is optimal from your output?
 The optimal threshold value from the output is 100, as it has the lowest average time of 6.435 ms.
 */
}
