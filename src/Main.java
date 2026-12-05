// UIManager dipakai untuk memasang Look and Feel sistem operasi sebelum UI dibangun
import javax.swing.UIManager;

/**
 * Titik masuk program Galeri Hewan.
 * Dipisah dari GaleriHewan agar konfigurasi Look and Feel terjadi sebelum UI dibangun.
 */
public class Main {

    // Method main adalah pintu masuk yang dipanggil saat program dijalankan
    public static void main(String[] args) {
        // Look and Feel sistem operasi dipasang lebih dulu agar bentuk tombol dan dialog sesuai gambar
        try {
            // Nama class LnF bawaan OS diambil agar tampilan mengikuti Windows/Linux/macOS pengguna
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        // Penanganan gagal memuat LnF: aplikasi tetap jalan dengan LnF default
        } catch (Exception e) {
            // Kegagalan memuat LnF tidak boleh menghentikan aplikasi, cukup memakai LnF default
            System.err.println("Gagal memuat Look and Feel sistem: " + e.getMessage());
        }
        // Frame dibuat setelah LnF siap supaya seluruh komponen mewarisi tampilan sistem
        GaleriHewan frame = new GaleriHewan();
        // Jendela baru ditampilkan di sini agar konstruktor tetap bisa dipakai untuk pengujian
        frame.setVisible(true);
    }
}
