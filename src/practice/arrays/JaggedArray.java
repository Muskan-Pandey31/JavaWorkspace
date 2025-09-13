package practice.arrays;

public class JaggedArray {
    public static void main(String[] args) {
        int[][] dArray = new int[2][];
        dArray[0] = new int[3];
        dArray[1] = new int[4];
        int counter = 0;
        for(int row=0; row <dArray.length; row++){
            for(int col=0; col < dArray[row].length; col++){
                dArray[row][col] = counter++;
            }
        }
        for(int row=0; row < dArray.length; row++){
            System.out.println();
            for(int col=0; col < dArray[row].length; col++){
                System.out.print(dArray[row][col] + " ");
            }
        }
    }
}
