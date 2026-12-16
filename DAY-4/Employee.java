public class Employee {
    int id;
    String name;
    int salary;

    public static void main(String[] args) {
        Employee firstEmployee = new Employee(12, "Jizz", 15000);
        Employee secondEmployee = new Employee(17, "Pragya", 14000);

        firstEmployee.displayDetails();
        secondEmployee.displayDetails();
    }
    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
    
    
    

