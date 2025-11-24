import java.util.ArrayList;
import java.util.Scanner;

public class Nasabahmainclass {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Nasabah> dataNasabah = new ArrayList<>();
    static ArrayList<Polis> dataPolis = new ArrayList<>();

    public static void main(String[] args) {
        int pilih;

        do {
            System.out.println("\n===== MENU APLIKASI =====");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Ubah Data Nasabah");
            System.out.println("5. Cek Status Polis");
            System.out.println("6. Hapus Data");
            System.out.println("7. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1 -> menuTambah();
                case 2 -> tampilkanSemua();
                case 3 -> cariData();
                case 4 -> ubahNasabah();
                case 5 -> cekStatusPolis();
                case 6 -> menuHapus();
                case 7 -> System.out.println("Keluar...");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 7);
    }

    static void menuTambah() {
        System.out.println("\n--- MENU TAMBAH DATA ---");
        System.out.println("1. Tambah Nasabah Kesehatan");
        System.out.println("2. Tambah Nasabah Jiwa");
        System.out.println("3. Tambah Polis");
        System.out.print("Pilih: ");
        int p = sc.nextInt(); sc.nextLine();

        switch (p) {
            case 1 -> tambahKesehatan();
            case 2 -> tambahJiwa();
            case 3 -> tambahPolis();
        }
    }

    static void tambahKesehatan() {
        System.out.print("ID Nasabah: ");
        String id = sc.nextLine();
        System.out.print("Nama: ");
        String nama = sc.nextLine();
        System.out.print("Umur: ");
        int umur = sc.nextInt(); sc.nextLine();
        System.out.print("Jenis Kelamin: ");
        String jk = sc.nextLine();
        System.out.print("Alamat: ");
        String alamat = sc.nextLine();
        System.out.print("Jenis Perawatan: ");
        String perawatan = sc.nextLine();
        System.out.print("Biaya Perbulan: ");
        double biaya = sc.nextDouble();

        dataNasabah.add(new NasabahKesehatan(id, nama, umur, jk, alamat, perawatan, biaya));
    }

    static void tambahJiwa() {
        System.out.print("ID Nasabah: ");
        String id = sc.nextLine();
        System.out.print("Nama: ");
        String nama = sc.nextLine();
        System.out.print("Umur: ");
        int umur = sc.nextInt(); sc.nextLine();
        System.out.print("Jenis Kelamin: ");
        String jk = sc.nextLine();
        System.out.print("Alamat: ");
        String alamat = sc.nextLine();
        System.out.print("Total Uang Dilindungi: ");
        double uang = sc.nextDouble();
        System.out.print("Biaya Perbulan: ");
        double biaya = sc.nextDouble();

        dataNasabah.add(new NasabahJiwa(id, nama, umur, jk, alamat, uang, biaya));
    }

    static void tambahPolis() {
        System.out.print("Nomor Polis: ");
        String nomor = sc.nextLine();
        System.out.print("Jenis Polis: ");
        String jenis = sc.nextLine();
        System.out.print("Status: ");
        String status = sc.nextLine();
        System.out.print("ID Nasabah Pemilik: ");
        String id = sc.nextLine();

        Nasabah pemilik = cariNasabahById(id);
        if (pemilik == null) {
            System.out.println("ID Nasabah tidak ditemukan!");
            return;
        }

        dataPolis.add(new Polis(nomor, jenis, status, pemilik));
    }

    static void tampilkanSemua() {
        System.out.println("\n--- DATA NASABAH ---");
        for (Nasabah n : dataNasabah) {
            System.out.println("--------------------");
            n.tampilkanInfo();
            System.out.println("Jenis Nasabah: " + n.getJenisNasabah());
        }

        System.out.println("\n--- DATA POLIS ---");
        for (Polis p : dataPolis) {
            System.out.println("--------------------");
            p.tampilkanPolis();
        }
    }

    static void cariData() {
        System.out.print("Masukkan ID Nasabah: ");
        String id = sc.nextLine();

        Nasabah n = cariNasabahById(id);
        if (n != null) n.tampilkanInfo();
        else System.out.println("Nasabah tidak ditemukan!");
    }

    static Nasabah cariNasabahById(String id) {
        for (Nasabah n : dataNasabah) {
            if (n.getId().equals(id)) return n;
        }
        return null;
    }

    static void ubahNasabah() {
        System.out.print("Masukkan ID Nasabah: ");
        String id = sc.nextLine();

        Nasabah n = cariNasabahById(id);
        if (n == null) {
            System.out.println("Nasabah tidak ditemukan!");
            return;
        }

        System.out.print("Nama baru: ");
        n.setNama(sc.nextLine());
        System.out.print("Alamat baru: ");
        n.setAlamat(sc.nextLine());
    }

    static void cekStatusPolis() {
        System.out.print("Masukkan Nomor Polis: ");
        String nomor = sc.nextLine();

        for (Polis p : dataPolis) {
            if (p.getNomorPolis().equals(nomor)) {
                System.out.println("Status: " + p.getStatus());
                return;
            }
        }
        System.out.println("Polis tidak ditemukan!");
    }

    static void menuHapus() {
        System.out.println("\n--- MENU HAPUS ---");
        System.out.println("1. Hapus Nasabah");
        System.out.println("2. Hapus Polis");
        System.out.print("Pilih: ");
        int p = sc.nextInt(); sc.nextLine();

        if (p == 1) hapusNasabah();
        else if (p == 2) hapusPolis();
    }

    static void hapusNasabah() {
        System.out.print("Masukkan ID Nasabah: ");
        String id = sc.nextLine();

        Nasabah n = cariNasabahById(id);
        if (n == null) {
            System.out.println("Nasabah tidak ditemukan!");
            return;
        }

        dataPolis.removeIf(p -> p.getPemilik().getId().equals(id));
        dataNasabah.remove(n);

        System.out.println("Nasabah dan polisnya dihapus.");
    }

    static void hapusPolis() {
        System.out.print("Masukkan Nomor Polis: ");
        String nomor = sc.nextLine();

        for (Polis p : dataPolis) {
            if (p.getNomorPolis().equals(nomor)) {
                dataPolis.remove(p);
                System.out.println("Polis dihapus.");
                return;
            }
        }

        System.out.println("Polis tidak ditemukan.");
    }
}
