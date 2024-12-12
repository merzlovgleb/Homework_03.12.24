public class Employee {


    private String id;
    private String name;
    private double salary;


    public Employee() {
        this.id = "";
        this.name = "";
        this.salary = 0.0;
    }


    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
        this.salary = 0.0;
    }


    public Employee(String id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }


    public String getId() {
        return id;
    }


    public String getName() {
        return name;
    }


    public double getSalary() {
        return salary;
    }


    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative.");
        }
    }


    public void raiseSalary(double percentage) {
        if (percentage > 0) {
            salary += salary * (percentage / 100);
        } else {
            System.out.println("Raise percentage must be positive.");
        }
    }


    public void raiseSalary(double amount, boolean isFixed) {
        if (isFixed) {
            if (amount > 0) {
                salary += amount;
            } else {
                System.out.println("Raise amount must be positive.");
            }
        } else {
            System.out.println("Use percentage raise for non-fixed amounts.");
        }
    }
}

