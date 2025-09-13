package demo.listdemo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeDriver {
    public static void main(String[] args) {
        Employee e = new Employee("Muskan", "Pandey", 30000);
        Employee e1 = new Employee("Monika", "Verma",1000);
        Employee e2 = new Employee("Nikita", "Sahoo",10000);
        Employee e3 = new Employee("Anjana", "Raghunandan", 26000);
        Employee e4 = new Employee("Raghini", "Sharma",11000);
        Employee e5 = new Employee("Mohini", "Pandit",16000);
        Employee e6 = new Employee("Rishita", "Mohanty",432);

        List<Employee> list = new ArrayList();
        list.add(e);
        list.add(e1);
        list.add(e2);
        list.add(e3);
        list.add(e4);
        list.add(e5);
        list.add(e6);

        List<String> nameStartingByM = list.stream().filter(employee -> employee.getName().startsWith("M")
                && employee.getSalary() > 10000).map(Employee::getName).collect(Collectors.toList());
        System.out.println(" Employee whose name which is starting by 'M' and whose salary is greater than 10000: " + nameStartingByM);

        List<String> employeeBySalary = list.stream().filter(employee -> employee.getName().startsWith("M"))
                .filter(s->s.getSalary()>10000).map(Employee::getName).collect(Collectors.toList());
        System.out.println(" Employee whose salary is greater than 10000: " + employeeBySalary);


    }
}
