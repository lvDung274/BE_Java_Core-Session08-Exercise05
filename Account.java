package vn.edu.rikkei.session08.ex5;

public class Account {
    private static int autoId = 1001;
    private String accountNumber;
    private String customerName;
    private double balance;

    public Account(String customerName, double balance) {
        this.accountNumber = "ACC-" + autoId++;
        this.customerName = customerName;
        this.balance = balance;
    }

    public void displayAccount() {
        System.out.printf("| Mã TK: %s | Chủ TK: %-21s |\n", accountNumber, customerName);
        System.out.printf("| -> Số dư hiện tại: %,.0f VNĐ                        |\n", balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
