import java.util.Arrays;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the windowsize");
        int windowsize=sc.nextInt();
            int max=arr[0];
            int[] maxarr=new int[size];
        for(int i=0; i<=arr.length-windowsize;i++){
            for(int j=i;j<i+windowsize;j++){
                if(arr[j]>max){
                    max=arr[j];
                     for(int k=0;k<size;k++){
                        maxarr[k]=max;
            }
                }

            }
           
        

        }
        System.out.println(Arrays.toString(maxarr));
       

        

        
    }
    
}
