package lrucache;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = List.of(new Employee(1, "him", "dep1", 100.0),
                new Employee(5, "sud", "dep2", 800.0),
                new Employee(3, "nothim","dep1", 700.0),
                new Employee(4, "notsud_", "dep2", 500.0),
                new Employee(2, "cat", "dep2", 300.0));

//        String e = employees.stream().map(Employee::getName).max(Comparator.comparingInt(String::length)).orElse("");
//        System.out.println(e);


//        Map<String, Double> avgSalaryByDept =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.averagingDouble(Employee::getSalary)
//                        ));
//        System.out.println(avgSalaryByDept);

//        Map<String, List<String>> result =
//                employees.stream()
//                        .collect(Collectors.groupingBy(
//                                Employee::getDepartment,
//                                Collectors.mapping(Employee::getName, Collectors.toList())
//                        ));
//        System.out.println(result);

    }

    static class Employee{
        private int id;
        private String name;
        private String department;
        private double salary;

        public Employee(int id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }

        public double getSalary() {
            return salary;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }
    }

    private static void testLinkedHasMapLRU(){
        LinkedHasMapLRU<Integer, String> linkedHasMapLRU = new LinkedHasMapLRU<>(5);
        linkedHasMapLRU.put(1, "one");
        linkedHasMapLRU.put(2, "two");
        linkedHasMapLRU.put(3, "three");
        linkedHasMapLRU.put(4, "four");
        linkedHasMapLRU.put(5, "five");
        System.out.println(linkedHasMapLRU.get(5));
        linkedHasMapLRU.put(6, "six");
        System.out.println(linkedHasMapLRU.get(1));
    }

    private static void testCustomLRU(){
        CustomLRU<Integer, String> customLRU = new CustomLRU<>(5);
        customLRU.put(1, "one");
        customLRU.put(2, "two");
        customLRU.put(3, "three");
        customLRU.put(4, "four");
        customLRU.put(5, "five");
        System.out.println(customLRU.get(5));
        customLRU.put(6, "six");
        System.out.println(customLRU.get(1));
    }

}
