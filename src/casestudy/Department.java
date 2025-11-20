/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package casestudy;

import java.util.ArrayList;

/**
 *
 * @author Quant
 */
public class Department {

    private String name;
    private ArrayList<Employee> employees;
    private final int MAX_SIZE = 10;

    public Department(String name, ArrayList<Employee> employees) {
        this.name = name;
        this.employees = employees;
    }

    public void addEmployee(Employee e) {
        if (employees.size() < MAX_SIZE) {
            employees.add(e);
        } else {
            System.out.println("Max employess has been reached");
        }

    }

    public void removeEmployee(Employee e) {
        employees.remove(e);
    }

    @Override
    public String toString() {
        return "Department{" + "name=" + name + ", employees=" + employees + '}';
    }

    public Employee searchEmployee(Integer id) {
        Employee output = null;
        for (Employee employee : employees) {
            if (employee.getID() != null && employee.getID().equals(id)) {
                output = employee;

            }
        }

        return output;
    }

    public double averageSalary() {
        double total = 0.0;

        for (Employee employee : employees) {
            total += employee.getSalary();
        }

        total = total / employees.size();

        return total;
    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(ArrayList<Employee> employees) {
        this.employees = employees;
    }
    
    public double totalSalary(){
        double total = averageSalary() * employees.size();
        
        return total;
    }
}
