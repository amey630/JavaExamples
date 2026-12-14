package com.amey.java8;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class NthHighestSalaryFinder {
    //  record Employee(int id, String name, Integer managerId, int deptId, double salary) {}

    public static void main(String[] args) {

        int nThHighSalary = 3;

        List<Employee> employees = List.of(
                new Employee(1, "Alice", 100, 10, 50001),
                new Employee(2, "Bob", 100, 10, 50002),
                new Employee(3, "Charlie", 100, 10, 50003),
                new Employee(4, "David", 100, 10, 50004),
                new Employee(5, "Eve", 101, 10, 50001),
                new Employee(6, "Frank", 101, 10, 50008),
                new Employee(7, "Grace", 101, 10, 50007),
                new Employee(8, "Heidi", 101, 10, 50004),
                new Employee(9, "Ivan", 200, 20, 50001),   // 9th highest
                new Employee(10, "Judy", 200, 20, 50002),  // Tied for 9th highest
                new Employee(11, "Mallory", 200, 20, 50007),
                new Employee(12, "Oscar", 200, 20, 50004)  // Group with < 9 distinct salaries
        );

        Map<String, List<Employee>> deptToManagerMap = employees.stream().collect(Collectors.groupingBy(e -> (e.getDeptId() + "-" + e.getManagerId())));
        for (Map.Entry<String, List<Employee>> employeeListbydeptManagerGroup : deptToManagerMap.entrySet()) {

            List<Employee> empList = employeeListbydeptManagerGroup.getValue();
            //empList.sort((a, b) -> a.getSalary().);
            Optional<Employee> first = empList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).skip(nThHighSalary-1).findFirst();

            System.out.println("for dept-manager " + employeeListbydeptManagerGroup.getKey() + " : "+nThHighSalary+"st/nd/rd high salary is : " + first.get().getSalary());


        }
    }

}
