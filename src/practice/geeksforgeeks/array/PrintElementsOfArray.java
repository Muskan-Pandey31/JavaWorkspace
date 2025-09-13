package practice.geeksforgeeks.array;

public class PrintElementsOfArray {

    void printArray(int arr[]) {
        //   code here


        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] +" ");
        }
    }
    public static void main(String[] args) {
        PrintElementsOfArray pea = new PrintElementsOfArray();
        pea.printArray(new int[]{1,2,3,4,5,6,7,8,9,10,11});

    }
}
