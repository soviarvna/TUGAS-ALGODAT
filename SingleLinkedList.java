
class NodeSingle {
    int data;
    NodeSingle next;

    NodeSingle(int data) {
        this.data = data;
    }
}

public class SingleLinkedList {
    NodeSingle head;

    void tambah(int data) {
        NodeSingle baru = new NodeSingle(data);

        if (head == null) {
            head = baru;
        } else {
            NodeSingle current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = baru;
        }
    }

    void hapusDepan() {
        if (head != null) {
            head = head.next;
        }
    }

    void hapusBelakang() {
        if (head == null) return;

        if (head.next == null) {
            head = null;
            return;
        }

        NodeSingle current = head;

        while (current.next.next != null) {
            current = current.next;
        }

        current.next = null;
    }

    void hapusTengah(int posisi) {
        if (head == null || posisi <= 0) return;

        NodeSingle current = head;

        for (int i = 0; i < posisi - 1; i++) {
            if (current.next == null) return;
            current = current.next;
        }

        if (current.next == null ||
            current.next.next == null) return;

        current.next = current.next.next;
    }

    void tampilkan() {
        NodeSingle current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        SingleLinkedList list = new SingleLinkedList();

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
