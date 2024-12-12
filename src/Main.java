public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("12345678", "Timur shevchuk", 100.0);
        account1.deposit(50);
        account1.withdraw(30, false);
        account1.withdraw(150, true);
        System.out.println(account1.getBalance());

        Order order = new Order("ORD001", "Tumur", 200.0);
        order.applyDiscount(10);
        order.applyDiscount(15, true);
        System.out.println(order.getTotalAmount());

        Employee emp = new Employee("E001", "Marina", 3000.0);
        emp.raiseSalary(10);
        emp.raiseSalary(500, true);
        System.out.println(emp.getSalary());
    }
}

