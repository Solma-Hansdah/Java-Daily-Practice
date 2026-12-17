public class Wave {
    public static void main(String[] args){
        int[] arr={2,4,6,8,11,13,16,18};

        Wave obj=new Wave();
        obj.WavePattern(arr);

        for(int ele : arr){
            System.out.print(ele +" ");
        }

    }
    public static void WavePattern(int[] arr){
        for(int i=0;i+1<arr.length;i+=2){
            int temp = arr[i];
            arr[i] = arr[i+1];
            arr[i+1] = temp;
        }
    }
}
