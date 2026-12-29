# customer
## 1. Struktur Project

```text
checkout-system/
└── src/
    └── com.checkout/
        ├── Main.java
        ├── model/
        │   ├── Customer.java
        │   ├── Product.java
        │   └── Cart.java
        ├── service/
        │   ├── CheckoutService.java
        │   └── PaymentService.java
        ├── payment/
        │   ├── Payment.java
        │   ├── CashPayment.java
        │   ├── TransferPayment.java
        │   └── Refundable.java
        └── discount/
            ├── Discount.java
            ├── PercentageDiscount.java
            └── FixedDiscount.java
  ```

## 2. Pembagian Tanggung Jawab

![Flow Project](src/assets/flow.png)

## 3. Fungsi Setiap Layer

| Class | Tanggung Jawab |
| :--- | :--- |
| `Main` | Membuat object dan menjalankan service |
| `CheckoutService` | Mengatur proses checkout |
| `PaymentService` | Mengatur pembayaran dan refund |
| `Customer` | Menyimpan data pelanggan dan saldo |
| `Product` | Menyimpan informasi produk |
| `Cart` | Menghitung subtotal belanja |
| `Discount` | Kontrak perhitungan diskon |
| `PercentageDiscount` | Diskon berdasarkan persentase |
| `FixedDiscount` | Diskon nominal tetap |
| `Payment` | Abstract class pembayaran |
| `Refundable` | Kontrak refund |
| `CashPayment` | Implementasi pembayaran tunai |
| `TransferPayment` | Implementasi pembayaran transfer |

---

## 4. Contoh Bagaimana `Main.java` Nantinya

`Main` hanya mengatur object dan memanggil service.

```java
public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("Yazid", 1000000);

        Product laptop = new Product("Laptop", 750000);
        Product mouse = new Product("Mouse", 150000);
        Product keyboard = new Product("Keyboard", 100000);

        Cart cart = new Cart();

        cart.addProduct(laptop);
        cart.addProduct(mouse);
        cart.addProduct(keyboard);

        CheckoutService checkoutService = new CheckoutService();

        checkoutService.checkout(
            customer,
            cart,
            new PercentageDiscount(10),
            "TRANSFER"
        );

    }
}
```
## 5. Contoh Tanggung Jawab `CheckoutService`

Nantinya alur di `CheckoutService` kurang lebih seperti ini:

```java
public class CheckoutService {

    public void checkout(
        Customer customer,
        Cart cart,
        Discount discount,
        String paymentMethod
    ) {

        // 1. Hitung subtotal
        // 2. Hitung diskon
        // 3. Hitung total pembayaran
        // 4. Pilih metode pembayaran
        // 5. Jalankan PaymentService
        // 6. Tampilkan hasil checkout

    }
}
```

## 6. Revisi Aturan Ujian Praktik

Beberapa aturan ditambahkan supaya sistem lebih realistis:

1. Checkout harus gagal jika saldo tidak mencukupi.
2. Saldo hanya berkurang jika pembayaran berhasil.
3. Diskon tidak boleh membuat total pembayaran negatif.
4. Refund hanya boleh dilakukan setelah pembayaran berhasil.
5. Refund hanya boleh dilakukan satu kali per transaksi.
6. Refund mengembalikan nominal yang benar-benar dibayarkan, bukan subtotal sebelum diskon.
7. `Main` tidak boleh berisi perhitungan bisnis.
8. `CheckoutService` tidak boleh mengubah saldo secara langsung; perubahan saldo dilakukan melalui `PaymentService` dan objek pembayaran.

> Satu hal penting: kita akan membedakan `CheckoutService` dengan `PaymentService`. Checkout mengatur keseluruhan proses belanja, sedangkan `PaymentService` fokus pada transaksi pembayaran.

## 7. Urutan Pengerjaan (Mulai dari `model`)

Urutannya diubah agar sesuai dengan arsitektur service layer:

1. `Customer.java`
2. `Product.java`
3. `Cart.java`
4. `Discount.java`
5. `PercentageDiscount.java`
6. `FixedDiscount.java`
7. `Payment.java`
8. `Refundable.java`
9. `CashPayment.java`
10. `TransferPayment.java`
11. `PaymentService.java`
12. `CheckoutService.java`
13. `Main.java`

Kita kerjakan bertahap. Setiap class akan diperiksa, dijelaskan kesalahannya sebelum koreksi, lalu diberi nilai.

### Tahap Pertama: `Customer.java`

Persyaratannya:

- `name` dan `balance` harus `private`.
- Buat constructor.
- Buat getter untuk `name` dan `balance`.
- Buat `reduceBalance(double amount)`.
- Buat `addBalance(double amount)`.
- Buat `showBalance()`.
- Validasi agar saldo tidak bisa negatif.