import java.util.Random;

public class SortingHub {

    /******************** Part 1 ********************
     * Implement TODOs below.
     */

    /**
     * Sorts the given array using a O(n2) implementation of Insertion Sort.
     * @param array The array to be sorted.
     * see insertionSortByRange(int[] array,int left, int right)
     */
    public static void insertionSort(int[] array) {
        // check array is null or empty
        if (array == null || array.length <= 1) return;
        insertionSortByRange(array, 0, array.length - 1);
    }
    /**
     * Helper method
     * Insertion sort only in range from left to right inclusive
     * @param array The array to be sorted.
     * @param left the first index of array
     * @param right the last index of array
     */

    private static void insertionSortByRange(int[] array,int left, int right){
        for (int j = left+1;j<=right;j++) {
            int key = array[j];
            int i = j - 1;
            while (i >= left && array[i] > key) {
                array[i + 1] = array[i];
                i = i - 1;
            }
            array[i + 1] = key;
        }
    }


    /**
     * Sorts the given array using a O(n log n) recursive implementation of Merge Sort.
     * @param array The array to be sorted.
     */
    public static void mergeSort(int[] array) {
        // handle null and base case
        if(array == null || array.length <=1) return ;
        mergeSortHelper(array,0,array.length-1);

    }

    /**
     * Helper method to handle sorting
     * Sorts the given array using a O(n log n) recursive implementation of Merge Sort.
     * @param left the first position index of array
     * @param right the last position index of array
     */

    private static void mergeSortHelper(int[] array,int left, int right){
        if (left >= right) return;

        // Find middle to split [left,...,right] into [left,middle] and [middle+1,right]
        int middle = left + (right - left) / 2;

        // Recursively sort the left half
        mergeSortHelper(array,left,middle);

        // Recursively sort the right half
        mergeSortHelper(array,middle+1, right);

        // merge 2 sorted half array into [left,right]
        merge(array,left,middle,right);
    }

    private static void merge(int[] array, int left, int middle, int right){
        // Create a temp array
        int[] tempArr = new int[right - left +1];

        // i points to current element in left half [left,...,middle]
        int i = left;

        // j points to current element in right half [middle+1,...,right]
        int j = middle +1;

        // to keep track the index of temp array
        int k = 0;

        // Merge by repeatedly taking the smaller of array[i] and array[j]
        while(i<=middle && j<= right ){
            if (array[i] <= array[j]){
                tempArr[k] = array[i];
                i++;
            }else{
                tempArr[k] = array[j];
                j++;
            }
            k++;
        }
        // Copy any remaining elements from left half
        while(i<= middle){
            tempArr[k] = array[i];
            i++;
            k++;
        }
        // Copy any remaining elements from right half
        while(j<= right){
            tempArr[k] = array[j];
            j++;
            k++;
        }

        // copy all elements of temp array to original array
        for(int l =0 ;l< tempArr.length;l++){
            array[left+ l] = tempArr[l];
        }
    }



    /**
     * Sorts the given array using a O(n log n) recursive implementation of Merge Sort,
     * but uses Insertion Sort for sub-arrays smaller than the given threshold.
     * @param array The array to be sorted.
     * @param threshold The sub-array size at which to switch to Insertion Sort.
     */
    public static void hybridSort(int[] array, int threshold) {
        // handle null and base case or empty array
        if(array == null || array.length <=1) return ;
        if (threshold < 0) threshold = 0;
        hybridSortHelper(array,0,array.length-1,threshold);

    }

    /**
     * Sorts the given array using a O(n log n) recursive implementation of Merge Sort,
     *  but uses Insertion Sort for sub-arrays smaller than the given threshold.
     *  Helper method to handle sorting
     *  @param array The array to be sorted.
     *  @param left the first position index of array or sub-array
     *  @param right the last position index of array or sub-array
     *  @param threshold The sub-array size at which to switch to Insertion Sort.
     */
    private static void hybridSortHelper(int[] array, int left, int right, int threshold){
        // Base case: 0 or 1 element
        if (left >= right ) return;

        // find the size of the sub-array
        int size = right - left +1;
        if (size < threshold){
            insertionSortByRange(array,left,right);
            return;
        }
        // Find middle to split [left,...,right] into [left,middle] and [middle+1,right]
        int middle = left + (right - left) / 2;

        // Recursively sort the left half using hybrid sort
        hybridSortHelper(array,left,middle, threshold);

        // Recursively sort the right half using hybrid sort
        hybridSortHelper(array,middle+1,right, threshold);

        // merge 2 sorted half array into [left,right]
        merge(array,left,middle,right);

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
     0 |        4.906
     10 |        3.074
     20 |        2.813
     30 |        2.853
     40 |        2.938
     50 |        2.873
     60 |        2.800
     70 |        2.750
     80 |        2.764
     90 |        2.846
     100 |       2.432

     * TODO: Answer this question inside this code comment: What threshold value is optimal from your output?

        The optimal threshold from my output is 100 , because it produced the smallest average time (2.432 ms).

     */
}