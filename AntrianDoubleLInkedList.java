public class AntrianDoubleLInkedList {
    private Pembeli head;
    private Pembeli tail;
    private int     counterAntrian; // auto-increment nomor antrian
 
    public AntrianDoubleLInkedList() {
        head            = null;
        tail            = null;
        counterAntrian  = 0;
    }
 
    public void tambahAntrian(String nama, String noHp) {
        counterAntrian++;
        Pembeli baru = new Pembeli(counterAntrian, nama, noHp);
 
        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            baru.prev = tail;
            tail.next = baru;
            tail      = baru;
        }
        System.out.println("Antrian berhasil ditambahkan dengan nomor: " + counterAntrian);
    }
 
    public void cetakAntrian() {
        if (head == null) {
            System.out.println("Antrian kosong.");
            return;
        }
        System.out.println("==============================");
        System.out.println("Daftar Antrian Pembeli");
        System.out.println("==============================");
        System.out.printf("%-12s %-20s %s%n", "No Antrian", "Nama", "No HP");
 
        Pembeli current = head;
        while (current != null) {
            System.out.printf("%-12d %-20s %s%n",
                    current.noAntrian, current.namaPembeli, current.noHp);
            current = current.next;
        }
    }
 
    public Pembeli hapusAntrian() {
        if (head == null) {
            System.out.println("Antrian kosong, tidak ada yang bisa dihapus.");
            return null;
        }
        Pembeli dihapus = head;
 
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            head      = head.next;
            head.prev = null;
        }
        dihapus.next = null;
        dihapus.prev = null;
        return dihapus;
    }
 
    public boolean isEmpty() {
        return head == null;
    }
}
