package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentTest {

    private Department department;
    private Department.Position developer;
    private Department.Position manager;

    private Employee ivanov;
    private Employee petrov;

    @BeforeEach
    void setUp() {
        department = new Department("IT Department");

        developer = department.addPosition("Developer");
        manager = department.addPosition("Manager");

        ivanov = new Employee("Ivanov");
        petrov = new Employee("Petrov");
    }

    @Test
    void getNameReturnsName() {
        assertEquals("IT Department", department.getName());
    }

    @Test
    void addPositionCreatesPosition() {
        assertEquals(2, department.getPositions().size());
    }

    @Test
    void addEmployeeToPosition() {
        developer.addEmployee(ivanov);

        assertEquals(List.of(ivanov), developer.getEmployees());
    }

    @Test
    void positionKeepsEmployeeHistory() {
        developer.addEmployee(ivanov);
        developer.addEmployee(petrov);

        assertEquals(2, developer.getEmployees().size());
    }

    @Test
    void differentPositionsHaveDifferentEmployees() {
        developer.addEmployee(ivanov);
        manager.addEmployee(petrov);

        assertEquals(List.of(ivanov), developer.getEmployees());
        assertEquals(List.of(petrov), manager.getEmployees());
    }

    @Test
    void findPositionsByEmployeeCount() {
        developer.addEmployee(ivanov);
        developer.addEmployee(petrov);
        manager.addEmployee(ivanov);

        List<Department.Position> result =
                department.findPositions(position ->
                        position.getEmployees().size() > 1);

        assertEquals(List.of(developer), result);
    }

    @Test
    void findPositionsByTitle() {
        List<Department.Position> result =
                department.findPositions(position ->
                        position.getTitle().equals("Manager"));

        assertEquals(List.of(manager), result);
    }

    @Test
    void findPositionsReturnsEmptyListWhenNothingMatches() {
        List<Department.Position> result =
                department.findPositions(position -> false);

        assertTrue(result.isEmpty());
    }

    @Test
    void toStringShowsPositionAndEmployees() {
        developer.addEmployee(ivanov);

        assertEquals("Developer: [Ivanov]", developer.toString());
    }
}