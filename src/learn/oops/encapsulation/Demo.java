package learn.oops.encapsulation;

public class Demo {

    private int id;
    private String name;
    private int age;

    int a = 10;

    {
        if (a > 0){

        }
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null) {
            this.name = name;
        } else {
            this.name = "Name can't be null";
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0)
            this.age = age;
    }
}
