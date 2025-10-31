import java.io.*;
import java.util.*;

// ===== Part a: Sum of Integers Using Autoboxing and Unboxing =====
class PartA {
    public static void run() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers (type 'done' to finish):");
        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("done")) break;
            try {
                // String Parsing + Autoboxing
                Integer num = Integer.parseInt(input);
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, try again.");
            }
        }

        int sum = 0;
        for (Integer num : numbers) {  // Unboxing happens automatically
            sum += num;
        }

        System.out.println("Sum of integers: " + sum);
    }
}

// ===== Part b: Serialization and Deserialization of a Student Object =====
class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    int studentID;
    String name;
    double grade;

    public Student(int studentID, String name, double grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return "Student ID: " + studentID + ", Name: " + name + ", Grade: " + grade;
    }
}

class PartB {
    public static void run() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Grade: ");
            double grade = sc.nextDouble();

            Student s = new Student(id, name, grade);

            // Serialization
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.ser"))) {
                oos.writeObject(s);
                System.out.println("Student object serialized successfully!");
            }

            // Deserialization
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.ser"))) {
                Student deserialized = (Student) ois.readObject();
                System.out.println("Deserialized Student: " + deserialized);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// ===== Part c: Menu-Based Employee Management System Using File Handling =====
class Employee {
    int id;
    String name;
    String designation;
    double salary;

    public Employee(int id, String name, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + designation + "," + salary;
    }

    public static Employee fromString(String data) {
        String[] parts = data.split(",");
        return new Employee(
            Integer.parseInt(parts[0]),
            parts[1],
            parts[2],
            Double.parseDouble(parts[3])
        );
    }
}

class PartC {
    private static final String FILE_NAME = "employees.txt";

    public static void run() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== Employee Management Menu =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addEmployee(sc);
                case 2 -> displayEmployees();
                case 3 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }

    private static void addEmployee(Scanner sc) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Designation: ");
            String desig = sc.nextLine();
            System.out.print("Enter Salary: ");
            double sal = sc.nextDouble();

            Employee emp = new Employee(id, name, desig, sal);
            writer.write(emp.toString());
            writer.newLine();
            System.out.println("Employee added successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void displayEmployees() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\n===== Employee Records =====");
            while ((line = reader.readLine()) != null) {
                Employee emp = Employee.fromString(line);
                System.out.println("ID: " + emp.id + ", Name: " + emp.name +
                        ", Designation: " + emp.designation + ", Salary: " + emp.salary);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No employee records found!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

// ===== Main Class =====
public class NimbusAssignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== Nimbus Java Assignment =====");
            System.out.println("1. Part A: Sum of Integers (Autoboxing/Unboxing)");
            System.out.println("2. Part B: Student Serialization/Deserialization");
            System.out.println("3. Part C: Employee Management System");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> PartA.run();
                case 2 -> PartB.run();
                case 3 -> PartC.run();
                case 4 -> {
                    System.out.println("Program Terminated.");
                    return;
                }
                default -> System.out.println("Invalid option, try again!");
            }
        }
    }
}
