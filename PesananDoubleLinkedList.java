public class PesananDoubleLinkedList {
    private Pesanan head;
    private Pesanan tail;

    public PesananDoubleLinkedList() {
        head = null;
        tail = null;
    }

    public void tambahPesanan(int kode, String nama, int harga, String namaPembeli) {
        Pesanan baru = new Pesanan(kode, nama, harga, namaPembeli);

        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            baru.prev = tail;
            tail.next = baru;
            tail = baru;
        }
    }

    public void cetakLaporan() {
        if (head == null) {
            System.out.println("Belum ada pesanan, silahkan tambahkan pesanan");
            return;
        }

        int size = hitungSize();
        Pesanan[] arr = new Pesanan[size];

        Pesanan cur = head;
        for (int i = 0; i < size; i++) {
            arr[i] = cur;
            cur = cur.next;
        }

        for (int i = 0; i < size - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < size; j++) {
                if (arr[j].namaPesanan.compareToIgnoreCase(
                        arr[minIndex].namaPesanan) < 0) {
                    minIndex = j;
                }
            }

            Pesanan temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        System.out.println("=== LAPORAN PESANAN (URUT NAMA PESANAN) ===");
        System.out.printf("%-14s %-20s %s%n",
                "Kode Pesanan", "Nama Pesanan", "Harga");

        int total = 0;

        for (Pesanan p : arr) {
            System.out.printf("%-14d %-20s %d%n",
                    p.kodePesanan, p.namaPesanan, p.harga);

            total += p.harga;
        }

        System.out.println("--------------------------------------");
        System.out.printf("%-14s %-20s %d%n",
                "", "TOTAL PENDAPATAN", total);
    }

    private int hitungSize() {
        int count = 0;
        Pesanan cur = head;

        while (cur != null) {
            count++;
            cur = cur.next;
        }

        return count;
    }
}