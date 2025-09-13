package demo;

public class FindLowestValueInThreeDArray {
    public static void main(String[] args) {
        int[][][] arr = {{
                {12, 35, 64, 84, 67},
                {65, 36, 22, 11, 85},
                {76, 101, 543, 632, 123, 631}
        }};

        int min = arr[0][0][0];

        for (int i = 0; i <= arr.length - 1; i++){
            for (int j = 0; j <= arr[i].length - 1; j++){
                for (int k = 0; k <= arr[i][j].length - 1; k++){
                    if (min > arr[i][j][k]){
                        min = arr[i][j][k];
                    }
                }
            }
        }

        System.out.println(min);
    }
}
