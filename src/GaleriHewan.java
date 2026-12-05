import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Aplikasi Galeri Hewan - Praktikum PBOL Pertemuan 9 (Masalah 1).
 * Menampilkan tiga hewan beserta suaranya, dapat disapa lewat menu, klik gambar, dan tombol.
 */
// Class utama mewarisi JFrame agar seluruh perilaku jendela tersedia langsung di dalam class ini
public class GaleriHewan extends JFrame {

    // Warna sorotan memakai biru murni agar sesuai kata "biru" pada ketentuan soal
    private static final Color WARNA_SOROT = Color.BLUE;

    // Ukuran sisi gambar hewan ditetapkan soal sebesar 190 piksel
    private static final int UKURAN_GAMBAR = 190;

    // Konstruktor merakit seluruh tampilan tanpa menampilkan jendela, agar frame bisa diuji sebelum tampil
    public GaleriHewan() {
        // Judul jendela wajib "Galeri Hewan" sesuai ketentuan soal
        setTitle("Galeri Hewan");
        // Ukuran jendela ditetapkan soal tepat 750 x 480 piksel
        setSize(750, 480);
        // Jendela dipusatkan di layar agar tidak muncul di pojok saat program dijalankan
        setLocationRelativeTo(null);
        // Tombol X tidak boleh langsung menutup, karena harus lewat dialog konfirmasi lebih dulu
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        // BorderLayout dengan jarak dipakai agar tiap bagian frame punya ruang napas yang rapi
        setLayout(new BorderLayout(10, 10));

        // Menu bar dipasang paling atas sesuai susunan menu pada gambar referensi
        setJMenuBar(buatMenuBar());
        // Tiga kartu hewan menempati bagian tengah frame
        add(buatPanelKartu(), BorderLayout.CENTER);
        // Tombol sapa diletakkan di bawah agar membentang selebar jendela
        add(buatTombolSapa(), BorderLayout.SOUTH);

        // WindowAdapter menangkap aksi tutup jendela untuk diarahkan ke dialog konfirmasi
        addWindowListener(new WindowAdapter() {
            // Aksi tutup jendela dialihkan ke satu method konfirmasi yang sama dengan menu Keluar
            @Override
            public void windowClosing(WindowEvent e) {
                // Method tunggal ini menjaga logika konfirmasi tidak ditulis dua kali
                konfirmasiKeluar();
            }
        });
    }

    // Method ini membangun menu bar beserta seluruh menu item dan aksinya
    private JMenuBar buatMenuBar() {
        // JMenuBar adalah wadah menu yang dipasang pada frame
        JMenuBar menuBar = new JMenuBar();

        // Menu File menampung aksi sapaan massal dan keluar
        JMenu menuFile = new JMenu("File");
        // Item ini menyapa semua hewan sekaligus lewat satu dialog
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        // Aksinya menampilkan pesan persis seperti pada gambar 4
        itemSapaSemua.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Semua hewan senang disapa olehmu!"));
        // Item ditambahkan lebih dulu agar posisinya di atas garis pemisah
        menuFile.add(itemSapaSemua);
        // Garis pemisah memisahkan aksi sapaan dari aksi keluar sesuai ketentuan
        menuFile.addSeparator();
        // Item Keluar memakai logika konfirmasi yang sama dengan tombol X jendela
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Aksi ini memanggil method konfirmasi bersama, bukan menutup langsung
        itemKeluar.addActionListener(e -> konfirmasiKeluar());
        // Item keluar diletakkan di bawah separator
        menuFile.add(itemKeluar);

        // Menu Bantuan menyediakan petunjuk penggunaan aplikasi
        JMenu menuBantuan = new JMenu("Bantuan");
        // Item petunjuk menampilkan tiga poin cara interaksi
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        // Dialog diberi judul "Petunjuk" dan berisi tiga poin sesuai gambar 6
        itemCaraInteraksi.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "- Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                        + "- Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                        + "- Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.",
                "Petunjuk",
                JOptionPane.INFORMATION_MESSAGE));
        // Item petunjuk menjadi satu-satunya isi menu Bantuan
        menuBantuan.add(itemCaraInteraksi);

        // Kedua menu dimasukkan berurutan agar File berada di kiri Bantuan
        menuBar.add(menuFile);
        // Menu Bantuan diletakkan setelah File
        menuBar.add(menuBantuan);
        // Menu bar dikembalikan untuk dipasang pada frame
        return menuBar;
    }

    // Method ini menyusun tiga kartu hewan dalam satu baris tiga kolom
    private JPanel buatPanelKartu() {
        // GridLayout 1x3 membagi area tengah menjadi tiga kolom sama lebar
        JPanel panel = new JPanel(new GridLayout(1, 3));
        // Latar putih dipakai agar kartu menyatu dengan tampilan pada gambar referensi
        panel.setBackground(Color.WHITE);
        // Padding di setiap sisi menjaga gambar tidak menempel ke tepi jendela
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Kartu pertama adalah Anjing dengan suara dan sapaan khasnya
        panel.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk",
                "Halo! Aku Anjing yang setia, guk guk!"));
        // Kartu kedua adalah Kucing, urutannya di tengah sesuai ketentuan soal
        panel.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow",
                "Hai! Aku Kucing yang manis, meow meow!"));
        // Kartu ketiga adalah Hamster di sisi kanan
        panel.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt",
                "Halo! Aku Hamster yang lincah, ciittt cittt!"));
        // Panel dikembalikan agar bisa dipasang di bagian tengah frame
        return panel;
    }

    // Satu method pembuat kartu dipanggil tiga kali dengan parameter berbeda agar kode tidak diduplikasi
    private JPanel buatKartuHewan(String nama, String namaFile, String suara, String sapaan) {
        // BoxLayout vertikal menumpuk gambar di atas label suara
        JPanel kartu = new JPanel();
        // Susunan Y_AXIS membuat gambar berada di atas teks suara
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        // Latar putih disamakan dengan panel induk agar tidak ada kotak abu-abu bawaan
        kartu.setBackground(Color.WHITE);
        // Padding vertikal memberi jarak antara gambar dan label suara
        kartu.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Ikon dimuat lewat method terpisah agar penanganan file hilang terpusat di satu tempat
        ImageIcon ikon = muatGambar(namaFile);
        // Label gambar menampilkan ikon hewan atau teks pengganti bila file tidak ditemukan
        JLabel labelGambar;
        // Jika ikon berhasil dimuat, tampilkan gambar hewan berukuran 190x190
        if (ikon != null) {
            // Ikon dipasang pada label agar bisa diberi mouse event
            labelGambar = new JLabel(ikon);
        } else {
            // Teks pengganti memakai nama file agar pengguna tahu file mana yang hilang
            labelGambar = new JLabel("[" + namaFile + " tidak ditemukan]");
            // Latar abu-abu menandai bahwa ini bukan gambar asli melainkan placeholder
            labelGambar.setOpaque(true);
            // Warna abu-abu terang dipilih agar teks tetap terbaca
            labelGambar.setBackground(new Color(210, 210, 210));
        }
        // Label gambar diratakan tengah secara horizontal di dalam kartu
        labelGambar.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Kursor tangan menandakan gambar dapat diklik, sesuai ketentuan bagian D
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Border awal disimpan agar bisa dipulihkan persis saat kursor keluar
        Border borderAwal = labelGambar.getBorder();
        // Warna teks awal disimpan supaya hover tidak mengubah warna secara permanen
        Color warnaTeksAwal = null;

        // Label suara ditampilkan di bawah gambar dengan huruf tebal
        JLabel labelSuara = new JLabel(suara);
        // Huruf tebal membedakan label suara dari teks biasa lain di kartu
        labelSuara.setFont(labelSuara.getFont().deriveFont(Font.BOLD));
        // Label suara ikut diratakan tengah agar sejajar dengan gambar
        labelSuara.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Warna awal label suara dicatat sebagai acuan saat hover berakhir
        warnaTeksAwal = labelSuara.getForeground();

        // Warna dan border awal disalin ke variabel final agar dapat dipakai di dalam inner class
        final Border borderNormal = borderAwal;
        // Warna teks normal juga disalin agar anonymous class dapat membacanya
        final Color warnaNormal = warnaTeksAwal;

        // MouseAdapter dipakai agar hanya event yang dibutuhkan yang perlu ditulis
        labelGambar.addMouseListener(new MouseAdapter() {
            // Saat kursor masuk, kartu diberi sorotan agar terasa interaktif
            @Override
            public void mouseEntered(MouseEvent e) {
                // Border biru tebal menjadi penanda visual bahwa gambar sedang disorot
                labelGambar.setBorder(new LineBorder(WARNA_SOROT, 3));
                // Teks suara diwarnai biru agar sorotan konsisten dengan border
                labelSuara.setForeground(WARNA_SOROT);
                // Tanda seru ditambahkan sebagai penegasan bahwa hewan sedang "bereaksi"
                labelSuara.setText(suara + "!");
            }

            // Saat kursor keluar, seluruh efek sorotan harus hilang kembali
            @Override
            public void mouseExited(MouseEvent e) {
                // Border dikembalikan ke kondisi semula agar tidak ada sisa sorotan
                labelGambar.setBorder(borderNormal);
                // Warna teks dipulihkan ke warna awal
                labelSuara.setForeground(warnaNormal);
                // Teks dikembalikan tanpa tanda seru, memakai nilai asli agar tidak menumpuk
                labelSuara.setText(suara);
            }

            // Klik pada gambar memunculkan sapaan khas hewan tersebut
            @Override
            public void mouseClicked(MouseEvent e) {
                // Judul dialog menyebut nama hewan agar pengguna tahu siapa yang menyapa
                JOptionPane.showMessageDialog(labelGambar,
                        nama + " berkata: \"" + sapaan + "\"",
                        "Sapa " + nama,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Gambar dimasukkan lebih dulu agar berada di atas label suara
        kartu.add(labelGambar);
        // Jarak vertikal kecil memisahkan gambar dari teks suara
        kartu.add(Box.createVerticalStrut(10));
        // Label suara diletakkan di bawah gambar
        kartu.add(labelSuara);
        // Kartu dikembalikan untuk ditempatkan pada panel grid
        return kartu;
    }

    // Tombol sapa membentang di bagian bawah dan menyapa ketiga hewan sekaligus
    private JButton buatTombolSapa() {
        // Teks tombol wajib sama persis dengan gambar referensi
        JButton tombol = new JButton("Sapa Mereka!");
        // Huruf tebal membuat tombol lebih menonjol sebagai aksi utama
        tombol.setFont(tombol.getFont().deriveFont(Font.BOLD));
        // Kursor tangan menandakan tombol dapat diklik
        tombol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Aksi tombol menampilkan empat baris sapaan sesuai gambar 2
        tombol.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Halo teman-teman kecil!\n"
                        + "Anjing: Guk Guk!\n"
                        + "Kucing: Meow Meow!\n"
                        + "Hamster: Ciittt Cittt!",
                "Sapaan Terkirim",
                JOptionPane.INFORMATION_MESSAGE));
        // Tombol dikembalikan agar dipasang pada posisi SOUTH frame
        return tombol;
    }

    // Method tunggal ini dipakai oleh tombol X jendela maupun menu Keluar
    private void konfirmasiKeluar() {
        // Dialog Ya/Tidak dipakai agar pengguna bisa membatalkan penutupan jendela
        int pilihan = JOptionPane.showConfirmDialog(this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION);
        // Program hanya berhenti bila pengguna memilih Ya
        if (pilihan == JOptionPane.YES_OPTION) {
            // Keluar dari aplikasi setelah konfirmasi disetujui
            System.exit(0);
        }
        // Bila memilih Tidak, method berakhir tanpa menutup jendela agar tetap terbuka
    }

    // Memuat gambar dari disk dan mengubah ukurannya tanpa memotong bagian gambar
    private ImageIcon muatGambar(String namaFile) {
        // ImageIcon membaca file berdasarkan isi, sehingga tetap aman untuk file gambar apa pun
        ImageIcon asli = new ImageIcon(namaFile);
        // Lebar negatif menandakan file tidak ditemukan atau gagal dibaca
        if (asli.getIconWidth() <= 0) {
            // Null dikembalikan agar pemanggil bisa menampilkan teks pengganti tanpa error
            return null;
        }
        // Gambar diskalakan ke 190x190 dengan interpolasi halus agar tidak pecah
        Image diskalakan = asli.getImage()
                .getScaledInstance(UKURAN_GAMBAR, UKURAN_GAMBAR, Image.SCALE_SMOOTH);
        // Ikon hasil skala dikembalikan dalam ukuran tepat sesuai ketentuan
        return new ImageIcon(diskalakan);
    }
}
