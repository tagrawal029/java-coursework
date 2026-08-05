import java.util.ArrayList;
public class filling2
{
    public static void main(String[] args)
    {
        int[] arr = new int[30]; 
        int space = 0;
        
        for (int i=0; i<arr.length; i++){
            if (i%2 == 0){
                space +=1; 
            }
            arr[i] = space; 
        }
        for (Integer elem: arr){
            System.out.println(elem);
        }
    }
}

