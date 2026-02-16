package org.kas.demos.Prac.Company_Interv.jpmc;

import java.util.*;

class Employee {
    int id;
    String name;
    Integer managerId; // Using Integer to allow null for the big boss

    public Employee(int id, String name, Integer managerId) {
        this.id = id;
        this.name = name;
        this.managerId = managerId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Integer getManagerId() { return managerId; }
}

public class Manager5 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        // Manager 1: Bob (ID: 1) - Will have 6 subordinates
        employees.add(new Employee(1, "Bob", 10));

        // Bob's 6 Subordinates
        employees.add(new Employee(2, "Alice", 1));
        employees.add(new Employee(3, "Charlie", 1));
        employees.add(new Employee(4, "David", 1));
        employees.add(new Employee(5, "Eve", 1));
        employees.add(new Employee(6, "Frank", 1));
        employees.add(new Employee(7, "Grace", 1));

        // Manager 2: John (ID: 20) - Will have only 2 subordinates
        employees.add(new Employee(20, "John", 10));
        employees.add(new Employee(21, "Ivy", 20));
        employees.add(new Employee(22, "Jack", 20));

        printTopManagers(employees);
    }

    public static void printTopManagers(List<Employee> employees) {
        // Step 1: Count subordinates per manager
        Map<Integer, Integer> counts = new HashMap<>();
        for (Employee e : employees) {
            if (e.getManagerId() != null) {
                int mId = e.getManagerId();
                counts.put(mId, counts.getOrDefault(mId, 0) + 1);
            }
        }

        // Step 2: Identify IDs with > 5 subordinates
        Set<Integer> targetIds = new HashSet<>();
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 5) {
                targetIds.add(entry.getKey());
            }
        }

        // Step 3: Match those IDs back to Names
        System.out.println("Managers with > 5 subordinates:");
        for (Employee e : employees) {
            if (targetIds.contains(e.getId())) {
                System.out.println("- " + e.getName());
            }
        }
    }
}

/*

stream

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = getEmployeeData(); // Assume this is your list

        // 1. Create a Frequency Map: ManagerId -> Subordinate Count
        Map<Integer, Long> managerCounts = employees.stream()
            .filter(e -> e.getManagerId() != null)
            .collect(Collectors.groupingBy(Employee::getManagerId, Collectors.counting()));

        // 2. Filter IDs with > 5 subordinates
        Set<Integer> topManagerIds = managerCounts.entrySet().stream()
            .filter(entry -> entry.getValue() > 5)
            .map(Map.Entry::getKey)
            .collect(Collectors.toSet());

        // 3. Print the names by matching IDs
        employees.stream()
            .filter(e -> topManagerIds.contains(e.getId()))
            .map(Employee::getName)
            .forEach(System.out::println);
    }
}

 */

