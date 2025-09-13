package learn.string.stringbuffer;

public class AddStrings {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        String[] names ={"John", "Doe", "Jane"};
        for(int i = 0; i < names.length; i++){
            sb.append(names[i]);
            if(i < names.length - 1){
                sb.append(", ");
            }
        }
        System.out.println(sb);
    }
}
