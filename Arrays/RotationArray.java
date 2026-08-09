import java.util.Arrays;

class RotationArray{
    public static void main(String[] args) {
        int[] arr = {1 ,2, 3,4,5};
       //rightRotate(arr, 2);
       leftRotate(arr, 2);
    }
    public static void rightRotate(int[] arr, int k){
        int n = arr.length;
        k = k%n;
        int[] temp = new int[k];
        for(int i = 0; i<k; i++){
            temp[i] = arr[n-k+i];
        }
        for(int i = n-k-1; i>=0; i--){
            arr[i+k] = arr[i];
        }
        for(int i = 0; i<k; i++){
            arr[i] = temp[i];
        }
        System.out.println(Arrays.toString(arr));
    }
     public static void leftRotate(int[] arr, int k){
        int n = arr.length;
        k = k%n;
        int[] temp = new int[k];
        for(int i = 0; i<k; i++){
            temp[i] = arr[i];
        }
        for(int i = k; i<n; i++){
            arr[i-k] = arr[i];
        }
        for(int i = n-k; i<n; i++){
            arr[i] = temp[i-(n-k)];
        }
        System.out.println(Arrays.toString(arr));
     }
}