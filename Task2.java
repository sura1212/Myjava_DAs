
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size:");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        // Store original array
        int[] original = arr.clone();

        // Sort array
        Arrays.sort(arr);

        HashMap<Integer, Integer> rank = new HashMap<>();

        int ranks = 1;
        int[] tmp = new int[size];

        // Assign ranks
        for (int i = 0; i < size; i++) {
            if (!rank.containsKey(arr[i])) {
                rank.put(arr[i], ranks++);
            }
        }

        // Replace elements with ranks
        for (int i = 0; i < size; i++) {
            tmp[i] = rank.get(original[i]);
        }

        System.out.println(Arrays.toString(tmp));

        sc.close();
    }
}
