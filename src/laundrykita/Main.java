package laundrykita;
import model.*;
import interfacepkg.*;
import exception.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        List<String> rekap = new ArrayList<>();

        while (true) {

            System.out.println("\n=== MENU LAUNDRY ===");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Keluar");
            System.out.print("Pilih: ");

            int menu = input.nextInt();
            input.nextLine();

            if (menu == 2) break;

            try {
                System.out.println("\n---DATA PELANGGAN---");
                System.out.print("Nama pelanggan: ");
                String nama = input.nextLine();

                System.out.print("Nomor telepon: ");
                String telp = input.nextLine();

                if (!telp.matches("\\d+")) {
                    System.out.println("Error: Nomor telepon harus angka!");
                    continue;
                }

                Pelanggan pelanggan = new Pelanggan(nama, telp);
                
                System.out.println("\n---DATA PAKET---");
                System.out.print("Harga dasar: ");
                double harga = input.nextDouble();
                input.nextLine();
                
                if (harga <= 0) {
                    throw new DataPaketTidakValidException("Harga dasar harus lebih dari 0!");
                }

                System.out.println("Jenis paket:");
                System.out.println("1. Regular");
                System.out.println("2. Express");
                System.out.print("pilih paket: ");
                int jenis = input.nextInt();
                input.nextLine();
                
                PaketCuci paket;

                if (jenis == 1) {
                    paket = new CuciRegular(harga);
                } else {
                    paket = new CuciExpress(harga);
                }

                double total = paket.hitungTotalBiaya();
                long totalHarga = (long) total; 

                String statusAntar = "-";
                if (paket instanceof LayananAntar) {
                    statusAntar = "Layanan Antar-Jemput Gratis LaundryKita";
                }

                String data = String.format("""
                                            Pelanggan : %s
                                            Paket     : %s
                                            Total     : Rp %d
                                            Antar     : %s""",
                        pelanggan.getNama(), paket.getNamaPaket(), totalHarga, statusAntar
                );

                rekap.add(data);

                System.out.println("[OK] Pesanan berhasil ditambahkan!");

            } catch (DataPaketTidakValidException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[ERROR] Input tidak valid!");
                input.nextLine();
            }
        }

        System.out.println("\n============ REKAP PESANAN ============");

        for (String r : rekap) {
            System.out.println(r);
            System.out.println("---------------------------------------"); 
        }
    
        System.out.println("=======================================");
    }
}