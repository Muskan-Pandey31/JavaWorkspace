package demo;

public class SubtractionBetweenIndex {
    public static void main(String[] args) {
        int[] arr = {10, 26, 74, 27, 31, 61};
        int max = arr[0];
        int min = arr[0];
        for (int i = 1; i < arr.length - 1; i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        System.out.println(max);


        for (int i = 1; i < arr.length - 1; i++){
            if(min > arr[i]){
                min = arr[i];
            }
        }
        System.out.println(min);
        System.out.println(max - min);

    }
}
