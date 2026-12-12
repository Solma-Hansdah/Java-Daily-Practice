import java.util.Scanner;
public class Product {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter The size:");
        int n=sc.nextInt();

        int[] arr=new int[n];
        System.out.print("Enter the Array Element:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Entered Element are:");{
            for(int i=0;i<n;i++)
            {
                System.out.print(arr[i]+" ");
            }
            int product=1;{
                for(int i=0;i<n;i++){
                    product*=arr[i];
                }
                System.out.print("product:"+product);
            }
        }
    }
}
