import java.util.ArrayList;
public class filling
{
    public static void main(String[] args)
    {
        int[] arr = new int[30]; 
        int space = 1;
        arr[0] = 1;
        for (int i=1; i<arr.length; i++){
            if (space<0){
                space = (space-1)*-1;
            }
            else{
                space = (space+1)*-1;
            }
            arr[i] = space; 
        }
        for (Integer elem: arr){
            System.out.println(elem);
        }
    }
}

