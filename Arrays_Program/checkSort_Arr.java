package Arrays_Program;

// check the array is sorted or not

public class checkSort_Arr {
    public static boolean isSorted(int arr[],int ind){
        if(ind== arr.length-1) return true;
        if(arr[ind]>=arr[ind+1]) return false;
        return isSorted(arr, ind+1);
        /*if(arr[ind]<arr[ind+1]){
             return isSorted(arr, ind+1);
        }else{
            return false;
        }*/
    }
    public static void main(String [] args){
      int arr [] = {1,2,3,5,5};
      System.out.println(isSorted(arr, 0));
    }
    
}
