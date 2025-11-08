import java.util.*;

class Person {
    String id;
    String name;
    String department;
    int totalLeaveDays = 0;  // Track how many days leave taken

    Person(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
}

class Student extends Person {
    int year;

    Student(String id, String name, String department, int year) {
        super(id, name, department);
        this.year = year;
    }
}

class Employee extends Person {
    String role;

    Employee(String id, String name, String department, String role) {
        super(id, name, department);
        this.role = role;
    }
}

class AttendanceRecord {
    String date;
    Person person;
    boolean isPresent;
    String reason;

    AttendanceRecord(String date, Person person, boolean isPresent, String reason) {
        this.date = date;
        this.person = person;
        this.isPresent = isPresent;
        this.reason = reason;
    }
}

public class Main {

    static List<Person> people = new ArrayList<>();
    static List<AttendanceRecord> records = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Attendance Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Employee");
            System.out.println("3. Mark Attendance");
            System.out.println("4. View Absentees");
            System.out.println("5. View Total Leave Days");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addStudent(sc); break;
                case 2: addEmployee(sc); break;
                case 3: markAttendance(sc); break;
                case 4: viewAbsentees(); break;
                case 5: viewTotalLeaveDays(); break;
                case 6: System.exit(0);
                default: System.out.println("Invalid choice.");
            }
        }
    }

    static void addStudent(Scanner sc) {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Year (1-4): ");
        int year = sc.nextInt(); sc.nextLine();

        people.add(new Student(id, name, department, year));
        System.out.println("Student added.");
    }

    static void addEmployee(Scanner sc) {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Role (Manager/Staff/etc.): ");
        String role = sc.nextLine();

        people.add(new Employee(id, name, department, role));
        System.out.println("Employee added.");
    }

    static void markAttendance(Scanner sc) {
        System.out.print("Enter Date (DD-MM-YYYY): ");
        String date = sc.nextLine();

        System.out.print("Enter Person ID: ");
        String id = sc.nextLine();

        Person person = null;
        for (Person p : people) {
            if (p.id.equals(id)) {
                person = p;
                break;
            }
        }

        if (person == null) {
            System.out.println("Person not found.");
            return;
        }

        System.out.print("Is Present? (yes/no): ");
        String presentInput = sc.nextLine();
        boolean isPresent = presentInput.equalsIgnoreCase("yes");

        String reason = "";
        if (!isPresent) {
            System.out.print("Enter Reason for Leave: ");
            reason = sc.nextLine();

            // Increase leave count by 1 day
            person.totalLeaveDays += 1;
        }

        records.add(new AttendanceRecord(date, person, isPresent, reason));
        System.out.println("Attendance marked.");
    }

    static void viewAbsentees() {
        System.out.println("\n--- Absentees List ---");

        for (AttendanceRecord record : records) {
            if (!record.isPresent) {
                System.out.println("Date: " + record.date);
                System.out.println("Name: " + record.person.name);
                System.out.println("ID: " + record.person.id);
                System.out.println("Department: " + record.person.department);

                if (record.person instanceof Student) {
                    Student s = (Student) record.person;
                    System.out.println("Year: " + s.year);
                }

                System.out.println("Reason: " + record.reason);
                System.out.println("-----------------------------");
            }
        }
    }

    static void viewTotalLeaveDays() {
        System.out.println("\n--- Total Leave Days for Each Person ---");

        for (Person p : people) {
            System.out.println("Name: " + p.name);
            System.out.println("ID: " + p.id);
            System.out.println("Department: " + p.department);
            System.out.println("Total Leave Days: " + p.totalLeaveDays);

            if (p instanceof Student) {
                System.out.println("Year: " + ((Student)p).year);
            } else if (p instanceof Employee) {
                System.out.println("Role: " + ((Employee)p).role);
            }

            System.out.println("----------------------------------");
        }
    }
}