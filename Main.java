// KOTAK UNTUK SINGLE dan CIRCULAR
class Node {
    int data;
    Node next;   // menunjuk ke kotak SESUDAHNYA

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}


// KOTAK UNTUK DOUBLE 
class NodeDouble {
    int data;
    NodeDouble next;   // menunjuk ke kotak SESUDAHNYA
    NodeDouble prev;   // menunjuk ke kotak SEBELUMNYA

    NodeDouble(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}


// SINGLE 
class AntrianSingle {
    Node head;   // kotak paling depan

    void tambah(int data) {
        Node nodeBaru = new Node(data);

        if (head == null) {
            head = nodeBaru;
        } else {
            Node sementara = head;

            while (sementara.next != null) {
                sementara = sementara.next;
            }

            sementara.next = nodeBaru;
        }

        System.out.println(data + " berhasil ditambahkan");
    }

    void hapus() {
        if (head == null) {
            System.out.println("Antrian kosong");
            return;
        }

        System.out.println(head.data + " berhasil dihapus");
        head = head.next;
    }

    void tampilkan() {
        Node sementara = head;

        System.out.print("Isi Antrian: ");

        while (sementara != null) {
            System.out.print(sementara.data + " ");
            sementara = sementara.next;
        }

        System.out.println();
    }
}


//DOUBLE 
class AntrianDouble {
    NodeDouble head;   // kotak paling depan
    NodeDouble tail;   // kotak paling belakang

    void tambah(int data) {
        NodeDouble nodeBaru = new NodeDouble(data);

        if (head == null) {
            head = nodeBaru;
            tail = nodeBaru;
        } else {
            tail.next = nodeBaru;     // kotak terakhir lama menunjuk ke kotak baru
            nodeBaru.prev = tail;     // kotak baru menunjuk mundur ke kotak terakhir lama
            tail = nodeBaru;          // tail pindah ke kotak baru
        }

        System.out.println(data + " berhasil ditambahkan");
    }

    void hapus() {
        if (head == null) {
            System.out.println("Antrian kosong");
            return;
        }

        System.out.println(head.data + " berhasil dihapus");

        head = head.next;

        if (head == null) {
            tail = null;              // antrian jadi kosong
        } else {
            head.prev = null;         // kotak depan yang baru tidak punya kotak sebelumnya
        }
    }

    void tampilkan() {
        NodeDouble sementara = head;

        System.out.print("Isi Antrian: ");

        while (sementara != null) {
            System.out.print(sementara.data + " ");
            sementara = sementara.next;
        }

        System.out.println();
    }
}


// CIRCULAR 
class AntrianCircular {
    Node head;   // kotak paling depan
    Node tail;   // kotak paling belakang

    void tambah(int data) {
        Node nodeBaru = new Node(data);

        if (head == null) {
            head = nodeBaru;
            tail = nodeBaru;
            tail.next = head;         // menunjuk ke dirinya sendiri
        } else {
            tail.next = nodeBaru;     // kotak terakhir lama menyambung ke kotak baru
            tail = nodeBaru;          // tail pindah ke kotak baru
            tail.next = head;         // kotak terakhir kembali menunjuk ke depan
        }

        System.out.println(data + " berhasil ditambahkan");
    }

    void hapus() {
        if (head == null) {
            System.out.println("Antrian kosong");
            return;
        }

        System.out.println(head.data + " berhasil dihapus");

        if (head == tail) {
            head = null;              // hanya 1 kotak, antrian jadi kosong
            tail = null;
        } else {
            head = head.next;         // head geser ke kotak berikutnya
            tail.next = head;         // kotak terakhir tetap menunjuk ke depan yang baru
        }
    }

    void tampilkan() {
        System.out.print("Isi Antrian: ");

        if (head == null) {
            System.out.println();
            return;
        }

        Node sementara = head;

        do {
            System.out.print(sementara.data + " ");
            sementara = sementara.next;
        } while (sementara != head);   // berhenti kalau sudah kembali ke depan

        System.out.println();
    }
}


//  PROGRAM UTAMA
public class Main {
    public static void main(String[] args) {

        // ===== SINGLE =====
        System.out.println("=== ANTRIAN SINGLE ===");
        AntrianSingle single = new AntrianSingle();
        single.tambah(10);
        single.tambah(20);
        single.tambah(30);
        single.tampilkan();
        single.hapus();
        single.tampilkan();
        single.tambah(40);
        single.tampilkan();

        // ===== DOUBLE =====
        System.out.println("\n=== ANTRIAN DOUBLE ===");
        AntrianDouble ganda = new AntrianDouble();
        ganda.tambah(10);
        ganda.tambah(20);
        ganda.tambah(30);
        ganda.tampilkan();
        ganda.hapus();
        ganda.tampilkan();
        ganda.tambah(40);
        ganda.tampilkan();

        // ===== CIRCULAR =====
        System.out.println("\n=== ANTRIAN CIRCULAR ===");
        AntrianCircular melingkar = new AntrianCircular();
        melingkar.tambah(10);
        melingkar.tambah(20);
        melingkar.tambah(30);
        melingkar.tampilkan();
        melingkar.hapus();
        melingkar.tampilkan();
        melingkar.tambah(40);
        melingkar.tampilkan();
    }
}