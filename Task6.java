import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        int maxSum=0;
         for (int i = 0; i < size; i++) {

            for (int j = i; j < size; j++) {

                for (int k = i; k <= j; k++) {
                    maxSum=arr[k]+arr[j]+arr[i];
                   
                }

                
            }
        }
        System.out.println("maxsum="+maxSum);

    }
    
}
