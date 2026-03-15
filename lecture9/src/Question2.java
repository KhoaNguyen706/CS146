import java.util.Arrays;
import java.util.Random;

public class Question2 {

    public static int partition(int[] arr , int l , int h){
        int i = l -1;
        for (int j = l; j < h;j++){
            if(arr[j] <= arr[h]){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                System.out.println("Swap at j=" + j + ": " + Arrays.toString(arr));
            }
        }
        int tmp = arr[i+1];
        arr[i+1] = arr[h];
        arr[h] = tmp;
        System.out.println("Final pivot swap: " + Arrays.toString(arr));
        return i+1;
    }

    public static void main(String[] args) {
        int size = 50;
        int trials = 15;
        Random rand = new Random();
        int[] masterArray = new int[size];
        for (int i = 0; i < size; i++) masterArray[i] = rand.nextInt(100);

        int p = partition(masterArray,0, masterArray.length-1);

        System.out.println(p);
        System.out.println(Arrays.toString(masterArray));

    }
}