import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter value of x");
        int x=sc.nextInt();
        System.out.println("enter value of y");
        int y=sc.nextInt();
        int xi,yi;
        for(int i=0; i<arr.length;i++){
            if(x==arr[i]){
                xi=x;

            }
            if(x==arr[i]){
                yi=y;
            } 
       
        }
        System.out.println("x-y"+ (x-y));
    }
    
}
