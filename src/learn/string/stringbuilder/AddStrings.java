package learn.string.stringbuilder;

public class AddStrings {
    public static void main(String[] args) {
        String[] names = {"John", "Doe", "Jane"};
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < names.length; i++){
            sb.append(names[i]);
            if(i < names.length - 1){
                sb.append(", ");
            }
        }
        System.out.println(sb);
    }
}
