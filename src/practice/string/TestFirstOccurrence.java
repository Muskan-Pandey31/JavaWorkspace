package practice.string;

public class TestFirstOccurrence {
    int firstOccurrence(String txt, String pat) {

        System.out.println(txt.indexOf(pat));
        return txt.indexOf(pat);
    }

    public static void main(String[] args){
        TestFirstOccurrence t = new TestFirstOccurrence();
        t.firstOccurrence("GeeksForGeeks", "Fr" );

    }
}
