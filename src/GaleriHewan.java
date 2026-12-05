// Komponen Swing (JFrame, JPanel, JLabel, JOptionPane, dll.) diambil dari satu paket utama
import javax.swing.*;
// Tipe Border dipakai untuk menyimpan dan memulihkan border gambar saat hover
import javax.swing.border.Border;
// EmptyBorder dipakai untuk memberi padding pada panel dan kartu
import javax.swing.border.EmptyBorder;
// LineBorder dipakai untuk membuat border biru saat gambar disorot
import javax.swing.border.LineBorder;
// Kelas AWT (Color, Font, Layout, Image, Cursor) dibutuhkan untuk pengaturan tampilan
import java.awt.*;
// InputEvent menyediakan konstanta tombol modifier untuk shortcut keyboard
import java.awt.event.InputEvent;
// KeyEvent menyediakan konstanta tombol keyboard yang dipakai sebagai accelerator
import java.awt.event.KeyEvent;
// MouseAdapter dipakai agar hanya event mouse yang diperlukan yang perlu ditulis
import java.awt.event.MouseAdapter;
// MouseEvent membawa informasi event mouse seperti posisi dan tombol yang ditekan
import java.awt.event.MouseEvent;
// WindowAdapter dipakai agar hanya event jendela yang diperlukan yang perlu ditulis
import java.awt.event.WindowAdapter;
// WindowEvent membawa informasi event jendela seperti aksi tutup
import java.awt.event.WindowEvent;
// BufferedImage dipakai untuk menggambar ikon aplikasi langsung di memori
import java.awt.image.BufferedImage;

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

    // Teks pesan menu "Sapa Semua Hewan" disimpan sebagai konstanta agar persis sesuai soal
    private static final String PESAN_SAPA_SEMUA = "Semua hewan senang disapa olehmu!";

    // Teks petunjuk disatukan di satu konstanta agar tiga poinnya mudah diperiksa kesesuaiannya
    private static final String PESAN_PETUNJUK =
            // Poin pertama menjelaskan efek hover yang tersedia pada gambar hewan
            "- Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                    // Poin kedua menjelaskan bahwa tiap gambar dapat diklik untuk menyapa
                    + "- Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                    // Poin ketiga menjelaskan fungsi tombol sapaan massal di bagian bawah
                    + "- Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.";

    // Teks empat baris sapaan pada tombol disimpan sebagai konstanta agar mudah dibaca
    private static final String PESAN_SAPA_MEREKA =
            // Baris pembuka menyapa ketiga hewan sekaligus
            "Halo teman-teman kecil!\n"
                    // Baris kedua menyebut suara anjing
                    + "Anjing: Guk Guk!\n"
                    // Baris ketiga menyebut suara kucing
                    + "Kucing: Meow Meow!\n"
                    // Baris keempat menyebut suara hamster
                    + "Hamster: Ciittt Cittt!";

    // Pesan konfirmasi keluar disimpan sebagai konstanta agar persis sesuai ketentuan soal
    private static final String PESAN_KONFIRMASI_KELUAR = "Kamu yakin gamau sapa mereka :(";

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
        // Ikon kustom dipasang agar jendela mudah dikenali di taskbar, bukan ikon Java bawaan
        setIconImage(buatIkonAplikasi());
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
        itemSapaSemua.addActionListener(e -> JOptionPane.showMessageDialog(this, PESAN_SAPA_SEMUA));
        // Shortcut Ctrl+S memudahkan pengguna menyapa semua hewan tanpa membuka menu
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        // Item ditambahkan lebih dulu agar posisinya di atas garis pemisah
        menuFile.add(itemSapaSemua);
        // Garis pemisah memisahkan aksi sapaan dari aksi keluar sesuai ketentuan
        menuFile.addSeparator();
        // Item Keluar memakai logika konfirmasi yang sama dengan tombol X jendela
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Aksi ini memanggil method konfirmasi bersama, bukan menutup langsung
        itemKeluar.addActionListener(e -> konfirmasiKeluar());
        // Shortcut Ctrl+Q menjadi kebiasaan umum untuk keluar dari aplikasi
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        // Item keluar diletakkan di bawah separator
        menuFile.add(itemKeluar);

        // Menu Bantuan menyediakan petunjuk penggunaan aplikasi
        JMenu menuBantuan = new JMenu("Bantuan");
        // Item petunjuk menampilkan tiga poin cara interaksi
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        // Dialog diberi judul "Petunjuk" dan berisi tiga poin sesuai gambar 6
        itemCaraInteraksi.addActionListener(e -> JOptionPane.showMessageDialog(this, PESAN_PETUNJUK, "Petunjuk", JOptionPane.INFORMATION_MESSAGE));
        // Tombol F1 dipilih karena sudah lazim dipakai untuk membuka bantuan
        itemCaraInteraksi.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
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
        panel.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk", "Halo! Aku Anjing yang setia, guk guk!"));
        // Kartu kedua adalah Kucing, urutannya di tengah sesuai ketentuan soal
        panel.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow", "Hai! Aku Kucing yang manis, meow meow!"));
        // Kartu ketiga adalah Hamster di sisi kanan
        panel.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Halo! Aku Hamster yang lincah, ciittt cittt!"));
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
        // Bila ikon gagal dimuat, tampilkan teks pengganti agar aplikasi tidak error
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

        // Padding transparan dipasang sejak awal dengan tebal sama seperti border hover,
        // supaya ukuran label tidak berubah (dan kartu tidak bergeser) saat border biru muncul
        final Border borderNormal = new EmptyBorder(3, 3, 3, 3);
        // Padding transparan langsung diterapkan agar kondisi awal dan hover berukuran sama
        labelGambar.setBorder(borderNormal);
        // Label suara ditampilkan di bawah gambar dengan huruf tebal
        JLabel labelSuara = new JLabel(suara);
        // Huruf tebal membedakan label suara dari teks biasa lain di kartu
        labelSuara.setFont(labelSuara.getFont().deriveFont(Font.BOLD));
        // Label suara ikut diratakan tengah agar sejajar dengan gambar
        labelSuara.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Warna awal label suara dicatat sebagai acuan saat hover berakhir
        Color warnaTeksAwal = labelSuara.getForeground();

        // Warna dan border awal disalin ke variabel final agar dapat dipakai di dalam inner class
        final Border borderNormalFinal = borderNormal;
        // Warna teks normal juga disalin agar anonymous class dapat membacanya
        final Color warnaNormal = warnaTeksAwal;

        // MouseAdapter dipakai agar hanya event yang dibutuhkan yang perlu ditulis
        labelGambar.addMouseListener(new MouseAdapter() {
            // Saat kursor masuk, kartu diberi sorotan agar terasa interaktif
            @Override
            public void mouseEntered(MouseEvent e) {
                // Border biru dipakai dengan tebal 3 piksel, sama seperti padding normal,
                // sehingga ukuran label tetap dan tata letak kartu tidak bergeser
                labelGambar.setBorder(new LineBorder(WARNA_SOROT, 3));
                // Teks suara diwarnai biru agar sorotan konsisten dengan border
                labelSuara.setForeground(WARNA_SOROT);
                // Tanda seru ditambahkan sebagai penegasan bahwa hewan sedang "bereaksi"
                labelSuara.setText(suara + "!");
            }

            // Saat kursor keluar, seluruh efek sorotan harus hilang kembali
            @Override
            public void mouseExited(MouseEvent e) {
                // Border dikembalikan ke padding transparan yang ukurannya sama,
                // sehingga gambar tidak bergeser saat sorotan dihapus
                labelGambar.setBorder(borderNormalFinal);
                // Warna teks dipulihkan ke warna awal
                labelSuara.setForeground(warnaNormal);
                // Teks dikembalikan tanpa tanda seru, memakai nilai asli agar tidak menumpuk
                labelSuara.setText(suara);
            }

            // Klik pada gambar memunculkan sapaan khas hewan tersebut
            @Override
            public void mouseClicked(MouseEvent e) {
                // Klik kanan tidak memicu sapaan, karena sudah ditangani popup menu
                if (SwingUtilities.isRightMouseButton(e)) {
                    // Klik kanan diabaikan di sini agar tidak muncul dialog ganda
                    return;
                }
                // Judul dialog menyebut nama hewan agar pengguna tahu siapa yang menyapa
                JOptionPane.showMessageDialog(labelGambar, nama + " berkata: \"" + sapaan + "\"", "Sapa " + nama, JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Menu pintasan klik kanan diserahkan ke Swing agar perilakunya konsisten di semua platform
        labelGambar.setComponentPopupMenu(buatPopupHewan(nama, suara, sapaan, labelGambar));

        // Gambar dimasukkan lebih dulu agar berada di atas label suara
        kartu.add(labelGambar);
        // Jarak vertikal kecil memisahkan gambar dari teks suara
        kartu.add(Box.createVerticalStrut(10));
        // Label suara diletakkan di bawah gambar
        kartu.add(labelSuara);
        // Kartu dikembalikan untuk ditempatkan pada panel grid
        return kartu;
    }

    // Menu pintasan dibuat terpisah agar kartu tetap ringkas dan popup bisa dipakai ulang
    private JPopupMenu buatPopupHewan(String nama, String suara, String sapaan, JComponent induk) {
        // JPopupMenu adalah menu yang muncul di posisi kursor saat klik kanan
        JPopupMenu popup = new JPopupMenu();
        // Item sapaan memberi aksi yang sama dengan klik kiri pada gambar
        JMenuItem itemSapa = new JMenuItem("Sapa " + nama);
        // Aksi item membuka dialog sapaan yang identik dengan klik kiri
        itemSapa.addActionListener(e -> JOptionPane.showMessageDialog(induk, nama + " berkata: \"" + sapaan + "\"", "Sapa " + nama, JOptionPane.INFORMATION_MESSAGE));
        // Item suara memberi tahu bunyi hewan tanpa membuka dialog sapaan
        JMenuItem itemSuara = new JMenuItem("Suara: " + suara);
        // Aksi ini menampilkan suara hewan dalam dialog ringkas
        itemSuara.addActionListener(e -> JOptionPane.showMessageDialog(induk, nama + " bersuara \"" + suara + "\"", "Suara " + nama, JOptionPane.INFORMATION_MESSAGE));
        // Item sapaan diletakkan paling atas sebagai aksi utama
        popup.add(itemSapa);
        // Item suara menyusul di bawahnya sebagai informasi tambahan
        popup.add(itemSuara);
        // Menu dikembalikan untuk dipasang pada label gambar
        return popup;
    }

    // Ikon aplikasi digambar sendiri agar tidak bergantung pada file gambar eksternal
    private Image buatIkonAplikasi() {
        // Ukuran 32 piksel cukup tajam untuk title bar maupun taskbar
        int ukuran = 32;
        // BufferedImage dipakai karena gambar dibuat langsung di memori
        BufferedImage ikon = new BufferedImage(ukuran, ukuran, BufferedImage.TYPE_INT_ARGB);
        // Graphics2D memberi kendali penuh atas bentuk dan warna ikon
        Graphics2D g = ikon.createGraphics();
        // Antialiasing membuat tepi ikon halus, tidak bergerigi
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Lingkaran biru menjadi latar ikon agar terlihat menonjol di title bar
        g.setColor(WARNA_SOROT);
        // Elips penuh memenuhi kanvas sebagai dasar ikon
        g.fillOval(0, 0, ukuran, ukuran);
        // Warna putih dipakai untuk simbol hewan di tengah ikon
        g.setColor(Color.WHITE);
        // Telinga kiri digambar sebagai segitiga agar bentuknya menyerupai kepala hewan
        g.fillPolygon(new int[]{6, 12, 3}, new int[]{14, 8, 8}, 3);
        // Telinga kanan dibuat simetris dengan telinga kiri
        g.fillPolygon(new int[]{26, 20, 29}, new int[]{14, 8, 8}, 3);
        // Kepala hewan digambar sebagai elips putih di tengah ikon
        g.fillOval(7, 9, 18, 16);
        // Mata kiri diberi warna gelap agar terbaca sebagai wajah
        g.setColor(WARNA_SOROT);
        // Mata kiri berukuran kecil dan bulat
        g.fillOval(11, 15, 3, 3);
        // Mata kanan dibuat sejajar dengan mata kiri
        g.fillOval(18, 15, 3, 3);
        // Hidung kecil di bawah mata melengkapi bentuk wajah
        g.fillOval(14, 19, 4, 3);
        // Sumber daya grafis dilepas agar tidak bocor
        g.dispose();
        // Ikon dikembalikan untuk dipasang pada frame
        return ikon;
    }

    // Tombol sapa membentang di bagian bawah dan menyapa ketiga hewan sekaligus
    private JButton buatTombolSapa() {
        // Teks tombol wajib sama persis dengan gambar referensi
        JButton tombol = new JButton("Sapa Mereka!");
        // Huruf tebal membuat tombol lebih menonjol sebagai aksi utama
        tombol.setFont(tombol.getFont().deriveFont(Font.BOLD));
        // Kursor tangan menandakan tombol dapat diklik
        tombol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Warna normal dicatat agar bisa dipulihkan setelah kursor meninggalkan tombol
        final Color warnaTombolNormal = tombol.getBackground();
        // Border normal ikut dicatat karena hover akan menggantinya sementara
        final Border borderTombolNormal = tombol.getBorder();
        // Tebal border normal diukur agar border hover bisa memakai ukuran yang sama persis,
        // sehingga ukuran tombol tidak berubah dan panel bawah tidak ikut bergeser
        final Insets insetsNormal = borderTombolNormal != null ? borderTombolNormal.getBorderInsets(tombol) : new Insets(0, 0, 0, 0);
        // Efek hover tambahan memberi umpan balik visual sebelum tombol diklik
        tombol.addMouseListener(new MouseAdapter() {
            // Saat kursor masuk, tombol diberi warna sorotan agar terasa responsif
            @Override
            public void mouseEntered(MouseEvent e) {
                // Latar diwarnai lebih terang sebagai penanda tombol sedang disorot
                tombol.setBackground(new Color(205, 228, 252));
                // Border biru memakai tebal yang sama dengan border asli, jadi ukuran tombol tetap
                tombol.setBorder(BorderFactory.createCompoundBorder(
                        // Garis biru menjadi penanda sorotan yang jelas terlihat
                        new LineBorder(WARNA_SOROT, 1),
                        // Padding dalam dikurangi setebal garis agar total tebal border tetap sama
                        // dengan aslinya, sehingga ukuran tombol tidak berubah saat hover
                        new EmptyBorder(Math.max(0, insetsNormal.top - 1), Math.max(0, insetsNormal.left - 1), Math.max(0, insetsNormal.bottom - 1), Math.max(0, insetsNormal.right - 1))));
            }

            // Saat kursor keluar, tombol harus kembali ke tampilan LnF aslinya
            @Override
            public void mouseExited(MouseEvent e) {
                // Warna latar dipulihkan agar tidak meninggalkan efek hover
                tombol.setBackground(warnaTombolNormal);
                // Border asli LnF dikembalikan supaya tampilan normal tidak berubah
                tombol.setBorder(borderTombolNormal);
            }
        });
        // Aksi tombol menampilkan empat baris sapaan sesuai gambar 2
        tombol.addActionListener(e -> JOptionPane.showMessageDialog(this, PESAN_SAPA_MEREKA, "Sapaan Terkirim", JOptionPane.INFORMATION_MESSAGE));
        // Tombol dikembalikan agar dipasang pada posisi SOUTH frame
        return tombol;
    }

    // Method tunggal ini dipakai oleh tombol X jendela maupun menu Keluar
    private void konfirmasiKeluar() {
        // Dialog Ya/Tidak dipakai agar pengguna bisa membatalkan penutupan jendela
        int pilihan = JOptionPane.showConfirmDialog(this, PESAN_KONFIRMASI_KELUAR, "Konfirmasi Keluar", JOptionPane.YES_NO_OPTION);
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
        Image diskalakan = asli.getImage().getScaledInstance(UKURAN_GAMBAR, UKURAN_GAMBAR, Image.SCALE_SMOOTH);
        // Ikon hasil skala dikembalikan dalam ukuran tepat sesuai ketentuan
        return new ImageIcon(diskalakan);
    }
}
