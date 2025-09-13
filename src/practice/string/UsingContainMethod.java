package practice.string;

import java.util.Arrays;

public class UsingContainMethod {
    /*Complete the function below*/

        public int remAnagrams(String s1, String s2) {
            // add code here.

            s1.toLowerCase();
            s2.toLowerCase();

            String[] arr = {s1};
            String[] arr1 = {s2};
            Arrays.sort(arr);
            System.out.println(Arrays.toString(arr));

            StringBuilder s = new StringBuilder(s1);

            s.delete(0,2);
            System.out.println(s.toString());
            System.out.println(s.deleteCharAt(1));

            return 0;
        }

        public static void main(String[] args){
            UsingContainMethod g = new UsingContainMethod();
            g.remAnagrams("bcadeh", "hea");
        }

}
