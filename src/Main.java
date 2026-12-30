
import discount.Discount;
import discount.FixedDiscount;
import discount.PercentageDiscount;
import model.Cart;
import model.CartItem;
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

    // Menyimpan banyak customer
    private static final List<Customer> customers = new ArrayList<>();

    // Menyimpan katalog produk
    private static final List<Product> products = new ArrayList<>();

    // Cart sementara
    private static final Cart cart = new Cart();

    private static final PaymentService paymentService =
            new PaymentService();

    private static final CheckoutService checkoutService =
            new CheckoutService(paymentService);

    public static void processTransaction() {

        Scanner scanner = new Scanner(System.in);
        int txCount = 1;

        while (true) {

            System.out.println("\n--- TRANSAKSI #" + txCount + " ---");
            System.out.println("1. Tambah Customer");
            System.out.println("2. Tambah Produk");
            System.out.println("3. Masukkan Produk ke Cart");
            System.out.println("4. Proses Checkout");
            System.out.println("5. Cek Saldo");
            System.out.println("6. Exit");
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

                case 5 -> doCheckBalance(scanner);

                case 6 -> {
                    System.out.println("Keluar dari program.");
                    scanner.close();
                    return;
                }

                default -> System.out.println("Menu tidak valid.");
            }
        }
    }

    // =========================
    // TAMBAH CUSTOMER
    // =========================

    public static void doCustomer(Scanner input) {

        System.out.print("Masukkan nama customer: ");
        String name = input.nextLine().trim();

        System.out.print("Masukkan saldo awal: ");
        double balance = readDouble(input);

        try {

            // Cek apakah customer sudah terdaftar
            if (findCustomer(name) != null) {
                System.out.println("Customer sudah terdaftar.");
                return;
            }

            Customer customer = new Customer(name, balance);

            customers.add(customer);

            System.out.println(
                    "Customer tersimpan. Saldo: " +
                            MoneyFormatter.format(customer.getBalance())
            );

        } catch (IllegalArgumentException e) {

            System.out.println("Validasi gagal: " + e.getMessage());
        }
    }

    // =========================
    // CARI CUSTOMER
    // =========================

    private static Customer findCustomer(String name) {

        if (name == null || name.isBlank()) {
            return null;
        }

        for (Customer customer : customers) {

            if (customer.getName().trim().equalsIgnoreCase(name.trim())) {
                return customer;
            }
        }

        return null;
    }

    // =========================
    // CEK SALDO
    // =========================

    public static void doCheckBalance(Scanner input) {

        System.out.print("Masukkan nama customer: ");
        String name = input.nextLine().trim();

        Customer customer = findCustomer(name);

        if (customer == null) {

            System.out.println("Customer tidak ditemukan.");
            return;
        }

        System.out.println(
                "Saldo terakhir " +
                        customer.getName() + " " +
                        MoneyFormatter.format(customer.getBalance())
        );
    }

    // =========================
    // TAMBAH PRODUK
    // =========================

    public static void doProduct(Scanner input) {

        System.out.print("Masukkan nama produk: ");
        String name = input.nextLine().trim();

        System.out.print("Masukkan harga produk: ");
        double price = readDouble(input);

        try {

            products.add(new Product(name, price));

            System.out.println(
                    "Produk ditambahkan (total katalog: " +
                            products.size() + ")."
            );

        } catch (IllegalArgumentException e) {

            System.out.println("Validasi gagal: " + e.getMessage());
        }
    }

    // =========================
    // TAMBAH PRODUK KE CART
    // =========================


    public static void doCart(Scanner input) {

        if (products.isEmpty()) {
            System.out.println("Belum ada produk. Pilih menu 2 dulu.");
            return;
        }

        System.out.println("\n--- DAFTAR PRODUK ---");

        for (int i = 0; i < products.size(); i++) {

            Product p = products.get(i);

            System.out.printf(
                    "%d. %s - %s%n",
                    i + 1,
                    p.getName(),
                    MoneyFormatter.format(p.getPrice())
            );
        }

        System.out.print("Pilih produk (pisahkan dengan koma): ");

        String choices = input.nextLine();

        String[] selectedProducts = choices.split(",");

        int addedCount = 0;

        for (String selected : selectedProducts) {

            try {

                int idx = Integer.parseInt(selected.trim()) - 1;

                if (idx < 0 || idx >= products.size()) {

                    System.out.println(
                            "Nomor produk tidak valid: " + selected.trim()
                    );

                    continue;
                }

                Product product = products.get(idx);

                System.out.print(
                        "Masukkan quantity " + product.getName() + ": "
                );

                int quantity = readInt(input);

                cart.addProduct(product, quantity);

                System.out.println(
                        "Berhasil menambahkan: " +
                                product.getName() +
                                " sebanyak " + quantity
                );

                addedCount++;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Input nomor produk tidak valid: " + selected.trim()
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "Gagal menambahkan produk: " + e.getMessage()
                );
            }
        }

        System.out.println(
                "\nTotal jenis produk berhasil ditambahkan: " + addedCount
        );

        showCart();
    }


    // =========================
    // CHECKOUT
    // =========================

    public static void doCheckout(Scanner input) {

        if (customers.isEmpty()) {

            System.out.println("Belum ada customer. Pilih menu 1 dulu.");
            return;
        }

        if (cart.getItems().isEmpty()) {
            System.out.println("Cart masih kosong. Pilih menu 3 dulu.");
            return;
        }

        // Pilih customer yang melakukan checkout
        System.out.print("Masukkan nama customer: ");
        String name = input.nextLine().trim();

        Customer customer = findCustomer(name);

        if (customer == null) {

            System.out.println("Customer tidak ditemukan.");
            return;
        }

        System.out.println(
                "Customer: " + customer.getName()
        );

        System.out.println(
                "Saldo: " + MoneyFormatter.format(customer.getBalance())
        );

        System.out.println(
                "Jenis diskon: 1. Tanpa diskon | 2. Persentase | 3. Nominal tetap"
        );

        System.out.print("Pilih diskon: ");

        int discountChoice = readInt(input);

        Discount discount = switch (discountChoice) {

            case 1 -> subtotal -> 0.0;

            case 2 -> {
                System.out.print(
                        "Masukkan persentase diskon (0-100): "
                );

                yield new PercentageDiscount(readDouble(input));
            }

            case 3 -> {
                System.out.print(
                        "Masukkan nominal diskon tetap: "
                );

                yield new FixedDiscount(readDouble(input));
            }

            default -> {
                System.out.println(
                        "Pilihan diskon tidak valid, dianggap tanpa diskon."
                );

                yield subtotal -> 0.0;
            }
        };

        System.out.print("Metode bayar (CASH / TRANSFER): ");

        String method = input.nextLine().trim().toUpperCase();

        try {

            Payment payment = checkoutService.checkout(
                    customer,
                    cart,
                    discount,
                    method
            );

            if (payment.isPaid()) {

                cart.clear();

                System.out.println(
                        "Keranjang dikosongkan setelah checkout berhasil."
                );

                System.out.print(
                        "Apakah ingin refund transaksi ini? (y/n): "
                );

                String refundAnswer = input.nextLine().trim();

                if (refundAnswer.equalsIgnoreCase("y")) {

                    paymentService.processRefund(customer, payment);
                }

            } else {

                System.out.println(
                        "Checkout gagal: isi keranjang dipertahankan agar bisa dicoba ulang."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Checkout gagal: " + e.getMessage()
            );
        }
    }

    // =========================
    // INPUT INTEGER
    // =========================

    private static int readInt(Scanner scanner) {

        while (!scanner.hasNextInt()) {

            System.out.print("Masukkan angka bulat: ");
            scanner.nextLine();
        }

        int value = scanner.nextInt();

        scanner.nextLine();

        return value;
    }

    // =========================
    // INPUT DOUBLE
    // =========================

    private static double readDouble(Scanner scanner) {

        while (!scanner.hasNextDouble()) {

            System.out.print("Masukkan angka valid: ");
            scanner.nextLine();
        }

        double value = scanner.nextDouble();

        scanner.nextLine();

        return value;
    }


    private static void showCart() {

        if (cart.getItems().isEmpty()) {
            System.out.println("Cart masih kosong.");
            return;
        }

        System.out.println("\n--- ISI KERANJANG ---");

        for (CartItem item : cart.getItems()) {

            Product product = item.getProduct();

            System.out.printf(
                    "%s | Harga: %s | Quantity: %d | Total: %s%n",
                    product.getName(),
                    MoneyFormatter.format(product.getPrice()),
                    item.getQuantity(),
                    MoneyFormatter.format(item.calculateTotal())
            );
        }

        System.out.println("--------------------------------");

        System.out.println(
                "Subtotal: " +
                        MoneyFormatter.format(cart.calculateSubTotal())
        );
    }


    public static void main(String[] args) {

        processTransaction();
    }
}
