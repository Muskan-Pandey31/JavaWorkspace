public class Muskan {
    public void a(Object obj){
        System.out.println("string");
    }

    public void a(String obj){
        System.out.println("string");
    }

    public static void main(String[] args) {
        Muskan m = new Muskan();
        m.a(null);
    }
}
