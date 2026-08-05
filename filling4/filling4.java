import java.util.ArrayList;
public class filling4
{
    public static void main(String[] args)
    {
        int[] arr = new int[30]; 
        int space = 1;
        arr[0] = 1;
        arr[1] = 1;
        
        for (int i=2; i<arr.length; i++){
            space=arr[i-2]+arr[i-1];
            arr[i] = space; 
        }
        for (int elem: arr){
            System.out.println(elem);
        }
    }
}
