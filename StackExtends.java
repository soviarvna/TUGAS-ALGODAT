// ---------- STACK: mewarisi SingleLinkedList ----------
class StackList extends SingleLinkedList {

    // Memasukkan data di ATAS tumpukan (depan list)
    void push(int data) {
        NodeSingle baru = new NodeSingle(data);

        baru.next = head;     // head diwarisi dari SingleLinkedList
        head = baru;          // kotak baru jadi kotak paling atas

        System.out.println(data + " berhasil dimasukkan");
    }

    // Mengambil data dari ATAS tumpukan
    void pop() {
        if (head == null) {
            System.out.println("Stack kosong");
            return;
        }

        System.out.println(head.data + " berhasil diambil");
        hapusDepan();         // method warisan dipakai ulang
    }

    // Melihat data paling atas tanpa mengambilnya
    void peek() {
        if (head == null) {
            System.out.println("Stack kosong");
            return;
        }

        System.out.println("Data paling atas: " + head.data);
    }

}


// PROGRAM UTAMA 
public class StackExtends {
    public static void main(String[] args) {

        StackList stack = new StackList();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.tampilkan();     // method warisan

        stack.peek();

        stack.pop();
        stack.tampilkan();

        stack.push(40);
        stack.tampilkan();
    }
}