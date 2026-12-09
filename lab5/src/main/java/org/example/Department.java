package org.example;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private String name;
    private List<Position> positions = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public class Position {
        private String title;
        private List<Employee> employees = new ArrayList<>();

        public Position(String title) {
            this.title = title;
        }

        public void addEmployee(Employee employee) {
            employees.add(employee);
        }

        public String getTitle() {
            return title;
        }

        public List<Employee> getEmployees() {
            return List.copyOf(employees);
        }

        @Override
        public String toString() {
            return title + ": " + employees;
        }
    }

    public Position addPosition(String title) {
        Position position = new Position(title);
        positions.add(position);
        return position;
    }

    public String getName() {
        return name;
    }

    public List<Position> getPositions() {
        return List.copyOf(positions);
    }

    public List<Position> findPositions(PositionFilter filter) {
        List<Position> result = new ArrayList<>();

        for (Position position : positions) {
            if (filter.test(position)) {
                result.add(position);
            }
        }

        return result;
    }
}