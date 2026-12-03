/*
package ClassesPracticePDF;

import java.util.Scanner;

class Employee{
    private int employeeID;
   private  String employeeName;
    private String department;
   private double basicSalary;

    Employee(int employeeID, String employeeName, String department, double basicSalary){
        this.employeeID = employeeID;
        this.employeeName = employeeName;
        this.department = department;
        this.basicSalary = basicSalary;
    }
    private double calculateHRA(){
        return this.basicSalary * 0.2;

    }
    private double calculateDA(){
        return this.basicSalary * 0.1;

    }
    private double calculateTax(double grossSalary){
        return grossSalary * 0.05;

    }

    private double calculateGrossSalary(){
        return this.basicSalary + this.calculateHRA() + calculateDA();

    }
    private double calculateSalary(){
        double grossSalary = this.calculateGrossSalary();
        return grossSalary - this.calculateTax(grossSalary);
    }
    void showSalary(){
        System.out.println("Employee ID: "+this.employeeID);
        System.out.println("Employee Name: "+this.employeeName);
        System.out.println("Department: " + this.department);
        System.out.println("Basic Salary: " + this.basicSalary);
        System.out.println("HRA: " + this.calculateHRA());
        System.out.println("DA: " + this.calculateDA());
        System.out.println("Tax: " + this.calculateTax(this.calculateGrossSalary()));

        System.out.println("Gross Salary: " + this.calculateGrossSalary());
        System.out.println("Net Salary: " + this.calculateSalary());


    }
}
public  class Assignment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee ID: ");

        int employeeID = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Employee Name: ");
        String employeeName = sc.nextLine();

        System.out.println("Enter Department Name: ");
        String department = sc.nextLine();

        System.out.println("Enter Salary: ");
        double basicSalary = sc.nextDouble();
        sc.nextLine();

        sc.close();

        Employee e1 = new Employee(employeeID,employeeName, department,basicSalary);
        e1.showSalary();




    }
}

 */
