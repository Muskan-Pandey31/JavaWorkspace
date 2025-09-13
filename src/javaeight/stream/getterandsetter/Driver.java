package javaeight.stream.getterandsetter;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.setName("Alice");
        e1.setDepartment("HR");
        e1.setSalary(8000);
        e1.setAge(30);

        Employee e2 = new Employee();
        e1.setName("BOB");
        e1.setDepartment("Finance");
        e1.setSalary(9500);
        e1.setAge(28);

        Employee e3 = new Employee();
        e1.setName("Muskan");
        e1.setDepartment("CSE");
        e1.setSalary(10000);
        e1.setAge(25);

        Employee e4 = new Employee();
        e1.setName("Diana");
        e1.setDepartment("Marketing");
        e1.setSalary(11000);
        e1.setAge(27);

        Employee e5 = new Employee();
        e1.setName("Eve");
        e1.setDepartment("Sales");
        e1.setSalary(10000);
        e1.setAge(29);

        Employee ep1 = new Employee("Muskan", "CSE", 10000, 25);
        Employee ep2 = new Employee("Nikita", "Psychology", 12000, 28);
        Employee ep3 = new Employee("Shivani", "CSE", 10000, 25);
        Employee ep4 = new Employee("Anjana", "Chemistry", 9000, 23);
        Employee ep5 = new Employee("Monika", "Chemistry", 9000, 28);
        Employee ep6 = new Employee("Rohan", "Physics", 9500, 26);
        Employee ep7 = new Employee("Priya", "Mathematics", 10500, 30);
        Employee ep8 = new Employee("Amit", "Biology", 8900, 27);
        Employee ep9 = new Employee("Sneha", "History", 9700, 29);
        Employee ep10 = new Employee("Karan", "Geography", 9200, 24);




        List<Employee> empList = new ArrayList();
        empList.add(ep1);
        empList.add(ep2);
        empList.add(ep3);
        empList.add(ep4);
        empList.add(ep5);
        empList.add(ep6);
        empList.add(ep7);
        empList.add(ep8);
        empList.add(ep9);
        empList.add(ep10);


        System.out.println(empList);

//

//         List<String> names = empList.stream().filter(e->Employee :: getSalary() > 9000).map(Employee::getName()).collect(Collectors.toList());

//      Q1. find employee having salary more than 9000

        List<String> names = empList.stream().filter(e -> e.getSalary() > 9000)
                .map(Employee::getName).collect(Collectors.toList());
        System.out.println(" Employee who having salary more than 9000 are: " + names);

//     Q2. Find employee who are in psychology department?

       List<String> nameByDepartment = empList.stream().filter(e -> e.getDepartment().equals("Psychology") )
               .map(Employee::getName).collect(Collectors.toList());
        System.out.println(" Employee who is in psychology department are: " + nameByDepartment);

//     Q3. Find employee whose age is equal to 25?

        List<String> nameByAge = empList.stream().filter(e -> e.getAge() == 25)
                .map(Employee::getName).collect(Collectors.toList());
        System.out.println(" Employee whose age equals 25 are: " + nameByAge);

//     Q4. Find employee whose name starts with "M"?

        List<String> nameByPrefixM = empList.stream().filter(e -> e.getName().startsWith("M"))
                .map(Employee::getName).collect(Collectors.toList());
        System.out.println(" Employee whose name starts with 'M' are: " + nameByPrefixM);

//     Q5. Find employee who are in chemistry department?

        List<String> nameByChemistryDepartment = empList.stream().filter(e -> e.getDepartment().equals("Chemistry"))
                .map(Employee::getName).collect(Collectors.toList());
        System.out.println(" Employee who are in chemistry department are: " + nameByChemistryDepartment);

    }
}
