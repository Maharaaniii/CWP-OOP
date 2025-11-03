package InterfaceExample;

// Interface 'Payable' digunakan sebagai kontrak yang harus dipatuhi oleh kelas yang mengimplementasikannya.
// Interface ini mendefinisikan perilaku dasar terkait perhitungan jumlah pembayaran.
public interface Payable {

    // Interface hanya berisi deklarasi method tanpa implementasi.
    // Setiap kelas yang mengimplementasikan 'Payable' wajib menyediakan implementasi dari method ini.
    double getPaymentAmount();

    // Method abstrak ini digunakan untuk mengembalikan nilai jumlah pembayaran (payment amount)
    // dalam bentuk tipe data double.
}
