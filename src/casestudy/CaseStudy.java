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
public class CaseStudy {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Employee james = new Employee(123, "James Author", 25000);
        Employee obi = new Employee(333, "Obinna Uche", 67000);
        ArrayList<Employee> SWE = new ArrayList();

        Department Software_Engineering = new Department("SWE", SWE);

        Software_Engineering.addEmployee(obi);
        Software_Engineering.addEmployee(james);

        System.out.println(Software_Engineering.toString());
        System.out.println(Software_Engineering.averageSalary());
        System.out.println("£" + Software_Engineering.totalSalary());

    }

}
