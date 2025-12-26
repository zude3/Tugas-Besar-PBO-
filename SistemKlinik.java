import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SistemKlinik implements OperasiData {
    // Collection Framework
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Dokter> listDokter = new ArrayList<>();

    public static void main(String[] args) {
        SistemKlinik app = new SistemKlinik();

        listDokter.add(new Dokter("Dr. Budi", "D01", 150000));
        listDokter.add(new Dokter("Dr. Siti", "D02", 100000));

        boolean running = true;
        while (running) {
            System.out.println("\n=== APLIKASI KLINIK SEHAT ===");
            System.out.println("1. Tambah Pasien");
            System.out.println("2. Lihat Data Pasien");
            System.out.println("3. Update Keluhan");
            System.out.println("4. Hapus Pasien");
            System.out.println("5. Hitung Biaya");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu: ");

            try {
                String input = scanner.nextLine();
                int menu = Integer.parseInt(input);

                switch (menu) {
                    case 1: app.tambahData(); break;
                    case 2: app.tampilkanData(); break;
                    case 3: app.ubahData(); break;
                    case 4: app.hapusData(); break;
                    case 5: app.hitungBiaya(); break;
                    case 0: 
                        System.out.println("Keluar...");
                        running = false; 
                        break;
                    default: System.out.println("Menu salah.");
                }
            } catch (Exception e) {
                System.out.println("Error input: " + e.getMessage());
            }
        }
    }

    @Override
    public void tambahData() {
        System.out.println("\n-- TAMBAH DATA --");
        try {
            System.out.print("ID Pasien : "); String id = scanner.nextLine();
            System.out.print("Nama      : "); String nama = scanner.nextLine();
            System.out.print("Tgl Lahir (yyyy-MM-dd): "); 
            Date tgl = new SimpleDateFormat("yyyy-MM-dd").parse(scanner.nextLine());
            System.out.print("Keluhan   : "); String keluhan = scanner.nextLine();

            // Panggil Constructor Pasien
            Pasien p = new Pasien(nama, id, tgl, keluhan);
            // Panggil DatabaseHelper (Create)
            DatabaseHelper.createPasien(p);
            
        } catch (Exception e) {
            System.out.println("[ERROR] Format tanggal salah.");
        }
    }

    @Override
    public void tampilkanData() {
        System.out.println("\n-- DATA PASIEN --");
        // Panggil DatabaseHelper (Read)
        ArrayList<Pasien> data = DatabaseHelper.readAllPasien();
        
        if (data.isEmpty()) {
            System.out.println("Data kosong.");
        } else {
            for (Pasien p : data) {
                System.out.println(p.getInfoLengkap());
            }
        }
    }

    @Override
    public void ubahData() {
        System.out.println("\n-- UPDATE DATA --");
        System.out.print("ID Pasien: "); String id = scanner.nextLine();
        System.out.print("Keluhan Baru: "); String keluhan = scanner.nextLine();
        
        // Panggil DatabaseHelper (Update)
        DatabaseHelper.updatePasien(id, keluhan);
    }

    @Override
    public void hapusData() {
        System.out.println("\n-- HAPUS DATA --");
        System.out.print("ID Pasien: "); String id = scanner.nextLine();
        
        // Panggil DatabaseHelper (Delete)
        DatabaseHelper.deletePasien(id);
    }

    public void hitungBiaya() {
        System.out.println("\n-- HITUNG BIAYA --");
        for(int i=0; i<listDokter.size(); i++) {
            System.out.println((i+1) + ". " + listDokter.get(i).getNama() + 
                               " (Rp" + listDokter.get(i).getTarif() + ")");
        }
        
        try {
            System.out.print("Pilih Dokter: ");
            int idx = Integer.parseInt(scanner.nextLine()) - 1;
            
            if(idx >= 0 && idx < listDokter.size()) {
                System.out.print("Biaya Obat: ");
                double obat = Double.parseDouble(scanner.nextLine());
                double total = listDokter.get(idx).getTarif() + obat;
                System.out.println("Total Bayar: Rp" + total);
            }
        } catch (Exception e) {
            System.out.println("Input salah.");
        }
    }
}