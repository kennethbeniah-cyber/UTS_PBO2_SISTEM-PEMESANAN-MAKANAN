
package com.mycompany.uts_pb02;
// Strategy Interface
interface PaymentStrategy {
    void processPayment(double amount);
}

// Concrete Strategies
class CashPayment implements PaymentStrategy {
    public void processPayment(double amount) {
        System.out.println("Membayar Rp" + amount + " menggunakan Tunai di Kasir.");
    }
}

class TransferPayment implements PaymentStrategy {
    public void processPayment(double amount) {
        System.out.println("Membayar Rp" + amount + " melalui Transfer Bank.");
    }
}

class EWalletPayment implements PaymentStrategy {
    public void processPayment(double amount) {
        System.out.println("Membayar Rp" + amount + " menggunakan Saldo E-Wallet.");
    }
}

// Context Class (SRP: Fokus pada transaksi)
class OrderProcessor {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }

    public void processOrder(Food food) {
        System.out.println("\n--- Detail Pesanan ---");
        System.out.println("Item: " + food.getName());
        System.out.println("Total: Rp" + food.getPrice());
        paymentStrategy.processPayment(food.getPrice());
    }
}
