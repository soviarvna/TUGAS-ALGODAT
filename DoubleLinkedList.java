
class NodeDouble {
    int data;
    NodeDouble next;
    NodeDouble prev;

    NodeDouble(int data) {
        this.data = data;
    }
}

public class DoubleLinkedList {
    NodeDouble head;
    NodeDouble tail;

    void tambah(int data) {
        NodeDouble baru = new NodeDouble(data);

        if (head == null) {
            head = tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }
    }

    void hapusDepan() {
        if (head == null) return;

        head = head.next;

        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }
    }

    void hapusBelakang() {
        if (tail == null) return;

        tail = tail.prev;

        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
    }

    void hapusTengah(int posisi) {
        if (head == null || posisi <= 0) return;

        NodeDouble current = head;

        for (int i = 0; i < posisi; i++) {
            if (current == null) return;
            current = current.next;
        }

        if (current == null || current == tail) return;

        current.prev.next = current.next;
        current.next.prev = current.prev;
    }

    void tampilkan() {
        NodeDouble current = head;

        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        DoubleLinkedList list = new DoubleLinkedList();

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
