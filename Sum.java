import java.util.Scanner;
public class Sum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENter the Size:");
        int n=sc.nextInt();
        int[] arr=new int[n];

        System.out.print("Enter thr Array Element:");

        for(int i=0;i<n;i++){
           arr[i]=sc.nextInt();
        }
        System.out.print("Enterd Array:");
        {
            for(int i=0;i<n;i++){
                if(arr[i]<0)
                System.out.println(arr[i]+" ");
            }
        }
        int sum =0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        System.out.println("Sum:"+sum);
    }
}
