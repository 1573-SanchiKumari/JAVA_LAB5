//Q3.  Define an interface Employee with a method getDetails() to get emplyee details as Empid
// and Ename. Also define a derived interface Manager with a method getDeptDetails() to get department
// details such as Deptid and Deptname.Then define a class Head which implements Manager interface and
// also prints all details of the employee. Write the complete program to display all details of one head
// of the department.

import java.util.Scanner;
interface Employee {
    void getDetails();
}
interface Managerr extends Employee {
    void getDeptDetails();
}
class Head implements Managerr {

    int empid, deptid;
    String ename, deptname;

    Scanner sc = new Scanner(System.in);
    public void getDetails() {
        System.out.print("Enter Employee ID: ");
        empid = sc.nextInt();

        System.out.print("Enter Employee Name: ");
        ename = sc.next();
    }
    public void getDeptDetails() {
        System.out.print("Enter Department ID: ");
        deptid = sc.nextInt();

        System.out.print("Enter Department Name: ");
        deptname = sc.next();
    }
    void display() {
        System.out.println("\n--- Head of Department Details ---");
        System.out.println("Employee ID   : " + empid);
        System.out.println("Employee Name : " + ename);
        System.out.println("Department ID : " + deptid);
        System.out.println("Department Name : " + deptname);
    }
    public static void main(String[] args) {
        Head h = new Head();
        h.getDetails();
        h.getDeptDetails();
        h.display();
    }
}
