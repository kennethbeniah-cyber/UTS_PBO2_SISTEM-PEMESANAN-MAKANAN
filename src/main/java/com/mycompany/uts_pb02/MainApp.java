
package com.mycompany.uts_pb02;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderProcessor processor = new OrderProcessor();

        System.out.println("=== Sistem Pemesanan Makanan (UTS PBO 2) ===");
        System.out.println("Pilih Menu: \n1. Pizza (50rb) \n2. Burger (25rb) \n3. Ramen (35rb)");
        System.out.print("Masukkan pilihan (1-3): ");
        String choice = scanner.nextLine();

        // Menggunakan Factory
        Food selectedFood = FoodFactory.createFood(choice);

        if (selectedFood != null) {
            System.out.println("\nPilih Metode Pembayaran: \n1. Tunai \n2. Transfer \n3. E-Wallet");
            System.out.print("Masukkan pilihan (1-3): ");
            String payChoice = scanner.nextLine();

            // Menentukan Strategy berdasarkan input
            switch (payChoice) {
                case "1": processor.setPaymentStrategy(new CashPayment()); break;
                case "2": processor.setPaymentStrategy(new TransferPayment()); break;
                case "3": processor.setPaymentStrategy(new EWalletPayment()); break;
                default: 
                    System.out.println("Metode pembayaran tidak valid.");
                    return;
            }

            processor.processOrder(selectedFood);
            System.out.println("\nStatus: Pesanan berhasil diproses!");
        } else {
            System.out.println("Menu tidak tersedia.");
        }
        
        scanner.close();
    }
}
