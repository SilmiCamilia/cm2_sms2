import java.util.Scanner;

public class RoyalDelish {
 
    static Scanner delishh = new Scanner(System.in);
 
    public static void main(String[] args) {
        AntrianDoubleLInkedList antrian = new AntrianDoubleLInkedList();
        PesananDoubleLinkedList pesanan = new PesananDoubleLinkedList();
 
        antrian.tambahAntrian("Ainra", "08224500000");
        antrian.tambahAntrian("Danra", "08224511111");
        antrian.tambahAntrian("Sanri", "08224522222");
 
        int pilihan;
        do {
            tampilMenu();
            System.out.print("Pilih menu : ");
            pilihan = delishh.nextInt();
            delishh.nextLine(); 
 
            switch (pilihan) {
                case 1 -> menuTambahAntrian(antrian);
                case 2 -> antrian.cetakAntrian();
                case 3 -> menuHapusAntrian(antrian, pesanan);
                case 4 -> pesanan.cetakLaporan();
                case 0 -> System.out.println("Anda telah keluar, Terimakasih");
                default -> System.out.println("Pilihan tidak valid");
            }
 
        } while (pilihan != 0);
    }
 
    static void tampilMenu() {
        System.out.println("==== ANTRIAN ROYAL DELISH ====");
        System.out.println("1. Tambah Antrian");
        System.out.println("2. Cetak Antrian");
        System.out.println("3. Hapus Antrian dan Pesan");
        System.out.println("4. Laporan Pesanan");
        System.out.println("0. Keluar");
    }
 
    static void menuTambahAntrian(AntrianDoubleLInkedList antrian) {
        System.out.print("Nama Pembeli : ");
        String nama = delishh.nextLine();
        System.out.print("No HP        : ");
        String noHp = delishh.nextLine();
        antrian.tambahAntrian(nama, noHp);
    }
 
    static void menuHapusAntrian(AntrianDoubleLInkedList antrian, PesananDoubleLinkedList pesanan) {
        if (antrian.isEmpty()) {
            System.out.println("Antrian kosong.");
            return;
        }
 
        Pembeli dilayani = antrian.hapusAntrian();
        System.out.println("Melayani = " + dilayani.namaPembeli);
 
        System.out.print("Kode Pesanan  = ");
        int kode = delishh.nextInt();
        delishh.nextLine();
        System.out.print("Nama Pesanan  = ");
        String namaMakanan = delishh.nextLine();
        System.out.print("Harga         = ");
        int harga = delishh.nextInt();
        delishh.nextLine();
 
        pesanan.tambahPesanan(kode, namaMakanan, harga, dilayani.namaPembeli);
        System.out.println(dilayani.namaPembeli + " telah memesan " + namaMakanan);
 
        antrian.cetakAntrian();
    }
}