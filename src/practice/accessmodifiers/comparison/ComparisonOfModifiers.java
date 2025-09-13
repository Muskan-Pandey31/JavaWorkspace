package practice.accessmodifiers.comparison;


class Private{
    private int i = 0;
    private void showElements(){
        System.out.println(i);
    }
}

class PrivateChild extends Private{


}

class Protected {
    protected int x = 11;
    protected int y = 31;
    protected void addElements(){
        System.out.println(x + y);
    }
}

class ProtectedChild extends Protected{

}

class Default {
    String name = "Siya";
    String name1 = "Ram";
    void concatenateName(){
        System.out.println(name + name1);
    }
}

class DefaultChild extends Default{

}

 class Public{
    public int l = 61;
    public int m = 11;
    public void subElements(){
        System.out.println(l - m);
    }

}

class PublicChild extends Public{

}
public class ComparisonOfModifiers {

    public static void main(String[] args) {

         int l = 61;
         int m = 11;


//      Parent Class Access

        Private pr = new Private();
//      pr.showElements(); // java: showElements() has private access in practice.accessmodifiers.comparison.Private

        Protected pro = new Protected();
        pro.addElements(); // 42

        Default def = new Default();
        def.concatenateName(); // SiyaRam

        Public pub = new Public();
        pub.subElements(); // 50

//      Child Class Access

        PrivateChild pc = new PrivateChild();
//      pc.showElements();
/*      java: cannot find symbol
        symbol:   method showElements()
        location: variable pc of type practice.accessmodifiers.comparison.PrivateChild */


        ProtectedChild proc = new ProtectedChild();
        proc.addElements(); //42

        DefaultChild dc = new DefaultChild();
        dc.concatenateName(); // SiyaRam

        PublicChild pubc = new PublicChild();
        pubc.subElements(); //50




    }
}


