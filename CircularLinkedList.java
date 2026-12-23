
class NodeCircular {
    int data;
    NodeCircular next;

    NodeCircular(int data) {
        this.data = data;
    }
}

public class CircularLinkedList {
    NodeCircular head;
    NodeCircular tail;

    void tambah(int data) {
        NodeCircular baru = new NodeCircular(data);

        if (head == null) {
            head = tail = baru;
            tail.next = head;
        } else {
            tail.next = baru;
            tail = baru;
            tail.next = head;
        }
    }

    void hapusDepan() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            tail.next = head;
        }
    }

    void hapusBelakang() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
            return;
        }

        NodeCircular current = head;

        while (current.next != tail) {
            current = current.next;
        }

        tail = current;
        tail.next = head;
    }

    void hapusTengah(int posisi) {
        if (head == null || posisi <= 0) return;

        NodeCircular current = head;

        for (int i = 0; i < posisi - 1; i++) {
            current = current.next;

            if (current == tail) return;
        }

        NodeCircular hapus = current.next;

        if (hapus == head || hapus == tail) return;

        current.next = hapus.next;
    }

    void tampilkan() {
        if (head == null) {
            System.out.println("List kosong");
            return;
        }

        NodeCircular current = head;

        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);

        System.out.println("(kembali ke head)");
    }

    public static void main(String[] args) {
        CircularLinkedList list = new CircularLinkedList();

        list.tambah(10);
        list.tambah(20);
        list.tambah(30);
        list.tambah(40);

        System.out.println("Data awal:");
        list.tampilkan();

        System.out.println("Hapus depan:");
        list.hapusDepan();
        list.tampilkan();

        System.out.println("Hapus tengah posisi 1:");
        list.hapusTengah(1);
        list.tampilkan();

        System.out.println("Hapus belakang:");
        list.hapusBelakang();
        list.tampilkan();
    }
}
