import java.util.Scanner;
public class All {
public static void main(String[] args){
    int[] arr=new int[7];
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the Element:");

    for(int i=0;i<7;i++){
        arr[i] = sc.nextInt();
    }
    System.out.print("Array Elements: ");

    for(int i=0;i<7;i++){
        System.out.print(arr[i]+" ");
    }
}
}
