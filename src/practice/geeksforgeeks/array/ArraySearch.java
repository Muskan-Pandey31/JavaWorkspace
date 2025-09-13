package practice.geeksforgeeks.array;

public class ArraySearch {
    static int search(int arr[], int x) {

        // Your code here

        for (int i = 0; i <= arr.length - 1; i++){
            if(x == arr[i]){
                return i;
            }
        }

        return -1;

    }
    public static void main(String[] args) {
        search(new int[]{1,2,3,4,5,6}, 3);

    }
}
