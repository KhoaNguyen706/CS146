import java.util.Random;
import java.util.Arrays;
public class ISortTest {
    public static void main(String[] args){
        int size = 50;
        int trials = 15;
        Random rand = new Random();
        int[] masterArray = new int[size];
        for (int i = 0; i < size; i++) masterArray[i] = rand.nextInt(100);


        System.out.println("Before: " + Arrays.toString(masterArray));
        SortingHub.hybridSort(masterArray,10);
        System.out.println("After : " + Arrays.toString(masterArray));
    }
}
