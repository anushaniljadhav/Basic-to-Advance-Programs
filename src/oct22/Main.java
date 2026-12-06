package oct22;

import java.util.Scanner;

abstract class Staff {
    protected int id;
    protected String name;

    Staff(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class OfficeStaff extends Staff {
    String department;

    OfficeStaff(int id, String name, String department) {
        super(id, name);
        this.department = department;
    }

    void display() {
        System.out.println("Staff ID: " + id);
        System.out.println("Staff Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("----------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of staff: ");
        int n = sc.nextInt();

        OfficeStaff[] s = new OfficeStaff[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Staff " + (i + 1));

            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            s[i] = new OfficeStaff(id, name, department);
        }

        System.out.println("\n----- Staff Details -----");

        for (int i = 0; i < n; i++) {
            s[i].display();
        }

        sc.close();
    }
}
