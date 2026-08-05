import java.util.ArrayList;
public class filling3
{
    public static void main(String[] args)
    {
        int[] arr = new int[30]; 
        int space = 1;
        arr[0] = 1;
        
        for (int i=1; i<arr.length; i++){
            space*=2;
            arr[i] = space; 
        }
        for (int elem: arr){
            System.out.println(elem);
        }
    }
}
