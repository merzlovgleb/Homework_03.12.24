public class Order {


    private String orderId;
    private String customerName;
    private double totalAmount;


    public Order() {
        this.orderId = "";
        this.customerName = "";
        this.totalAmount = 0.0;
    }


    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.totalAmount = 0.0;
    }


    public Order(String orderId, String customerName, double totalAmount) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.totalAmount = totalAmount;
    }


    public String getOrderId() {
        return orderId;
    }


    public String getCustomerName() {
        return customerName;
    }


    public double getTotalAmount() {
        return totalAmount;
    }


    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }


    public void applyDiscount(double percentage) {
        if (percentage > 0 && percentage <= 100) {
            totalAmount -= totalAmount * (percentage / 100);
        } else {
            System.out.println("Discount percentage must be between 0 and 100.");
        }
    }


    public void applyDiscount(double amount, boolean isFixed) {
        if (isFixed) {
            if (amount > 0 && totalAmount >= amount) {
                totalAmount -= amount;
            } else {
                System.out.println("Invalid fixed discount amount.");
            }
        } else {
            System.out.println("Use percentage discount for non-fixed amounts.");
        }
    }
}
