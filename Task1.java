import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size:");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        int missing = 1;

        while (true) {
            boolean found = false;

            for (int i = 0; i < size; i++) {
                if (arr[i] == missing) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                break;
            }

            missing++;
        }

        System.out.println("Smallest Missing Positive: " + missing);
    }
}