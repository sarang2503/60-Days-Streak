public class ReverseArray{
    public static void main(String[] args){

        int []arr={2,4,5,3,7,5};
        int []copy=arr;
        int len=arr.length;  
        for(int i=0;i<len/2;i++){
            int temp=arr[i];
            arr[i]=arr[len-1-i];
            arr[len-1-i]=temp;

        }
        for(int i: arr){
            System.out.print(i+ " | ");
        }      

    }
}