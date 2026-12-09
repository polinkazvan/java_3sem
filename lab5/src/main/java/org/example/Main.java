package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Department department = new Department("IT Department");
        Department.Position developer =
                department.addPosition("Developer");
        Department.Position manager =
                department.addPosition("Manager");
        Department.Position designer =
                department.addPosition("Designer");

        developer.addEmployee(new Employee("Ivanov"));
        developer.addEmployee(new Employee("Petrov"));
        developer.addEmployee(new Employee("Sidorov"));

        manager.addEmployee(new Employee("Smirnov"));
        manager.addEmployee(new Employee("Kozlov"));

        designer.addEmployee(new Employee("Sokolov"));

        System.out.println("Department: " + department.getName());

        System.out.println("\nAll positions:");
        department.getPositions().forEach(System.out::println);

        List<Department.Position> result =
                department.findPositions(new PositionFilter() {
                    @Override
                    public boolean test(Department.Position position) {
                        return position.getEmployees().size() > 1;
                    }
                });

        System.out.println("\nPositions with more than one employee:");
        result.forEach(System.out::println);

        List<Department.Position> developers =
                department.findPositions(position ->
                        position.getTitle().equals("Developer"));

        System.out.println("\nDeveloper position:");
        developers.forEach(System.out::println);

        List<Department.Position> sorted =
                new ArrayList<>(department.getPositions());

        sorted.sort(new Comparator<Department.Position>() {
            @Override
            public int compare(Department.Position a,
                               Department.Position b) {
                return a.getTitle().compareTo(b.getTitle());
            }
        });

        System.out.println("\nSorted positions:");
        sorted.forEach(System.out::println);
    }
}