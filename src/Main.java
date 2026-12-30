import discount.Discount;
import discount.FixedDiscount;
import discount.PercentageDiscount;
import model.Cart;
import model.Customer;
import model.Product;
import payment.Payment;
import service.CheckoutService;
import service.PaymentService;
import util.MoneyFormatter;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Customer currentCustomer;
    private static final List<Product> products = new ArrayList<>();
    private static final Cart cart = new Cart();

    public static void processTransaction() {
        Scanner scanner = new Scanner(System.in);
        int txCount = 1;

        while (true) {
            System.out.println("\n--- TRANSAKSI #" + txCount + " ---");
            System.out.println("1. Tambah Customer");
            System.out.println("2. Tambah Produk");
            System.out.println("3. Masukkan Produk ke Cart");
            System.out.println("4. Proses Checkout");
            System.out.println("5. Exit");
            System.out.print("Silahkan pilih menu: ");

            int menu = readInt(scanner);

            switch (menu) {
                case 1 -> doCustomer(scanner);
                case 2 -> doProduct(scanner);
                case 3 -> doCart(scanner);
                case 4 -> {
                    doCheckout(scanner);
                    txCount++;
                }
                case 5 -> {
                    System.out.println("Keluar dari program.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Menu tidak valid.");
            }
        }
    }

    public static void doCustomer(Scanner input) {
        System.out.print("Masukkan nama customer: ");
        String name = input.nextLine().trim();

        System.out.print("Masukkan saldo awal: ");
        double balance = readDouble(input);

        currentCustomer = new Customer(name, balance);
        System.out.println("Customer tersimpan. Saldo: " + MoneyFormatter.format(currentCustomer.getBalance()));
    }

    public static void doProduct(Scanner input) {
        System.out.print("Masukkan nama produk: ");
        String name = input.nextLine().trim();

        System.out.print("Masukkan harga produk: ");
        double price = readDouble(input);

        products.add(new Product(name, price));
        System.out.println("Produk ditambahkan (total katalog: " + products.size() + ").");
    }

    public static void doCart(Scanner input) {
        if (products.isEmpty()) {
            System.out.println("Belum ada produk. Pilih menu 2 dulu.");
            return;
        }

        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            System.out.println((i + 1) + ". " + p.getName() + " - " + p.getPrice());
        }
        System.out.print("Pilih nomor produk: ");
        int idx = readInt(input) - 1;

        if (idx < 0 || idx >= products.size()) {
            System.out.println("Pilihan produk tidak valid.");
            return;
        }

        cart.addProduct(products.get(idx));
        System.out.println("Produk masuk ke cart.");
    }

    public static void doCheckout(Scanner input) {
        if (currentCustomer == null) {
            System.out.println("Customer belum diisi. Pilih menu 1 dulu.");
            return;
        }
        if (cart.getProducts().isEmpty()) {
            System.out.println("Cart masih kosong. Pilih menu 3 dulu.");
            return;
        }

        System.out.println("Jenis diskon: 1. Tanpa diskon | 2. Persentase | 3. Nominal tetap");
        System.out.print("Pilih diskon: ");
        int discountChoice = readInt(input);

        Discount discount = switch (discountChoice) {
            case 1 -> subtotal -> 0.0;
            case 2 -> {
                System.out.print("Masukkan persentase diskon (0-100): ");
                yield new PercentageDiscount(readDouble(input));
            }
            case 3 -> {
                System.out.print("Masukkan nominal diskon tetap: ");
                yield new FixedDiscount(readDouble(input));
            }
            default -> {
                System.out.println("Pilihan diskon tidak valid, dianggap tanpa diskon.");
                yield subtotal -> 0.0;
            }
        };

        System.out.print("Metode bayar (CASH / TRANSFER): ");
        String method = input.nextLine().trim().toUpperCase();

        PaymentService paymentService = new PaymentService();
        CheckoutService checkoutService = new CheckoutService(paymentService);

        try {
            Payment payment = checkoutService.checkout(currentCustomer, cart, discount, method);

            if (payment.isPaid()) {
                cart.clear();
                System.out.println("Keranjang dikosongkan setelah checkout berhasil.");

                System.out.print("Apakah ingin refund transaksi ini? (y/n): ");
                String refundAnswer = input.nextLine().trim();
                if (refundAnswer.equalsIgnoreCase("y")) {
                    paymentService.processRefund(currentCustomer, payment);
                }
            } else {
                System.out.println("Checkout gagal: isi keranjang dipertahankan agar bisa dicoba ulang.");
            }
        } catch (Exception e) {
            System.out.println("Checkout gagal: " + e.getMessage());
        }
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Masukkan angka bulat: ");
            scanner.nextLine();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // buang sisa newline
        return value;
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Masukkan angka valid: ");
            scanner.nextLine();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // buang sisa newline
        return value;
    }

    public static void main(String[] args) {
        processTransaction();
    }
}