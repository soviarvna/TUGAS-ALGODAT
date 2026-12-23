# Implementasi Struktur Data Menggunakan Java

## Identitas
- **Nama:** SOVIA ROVANA FIKRI
- **NIM:** F1D02510027

## Deskripsi
Program ini merupakan kumpulan implementasi struktur data menggunakan bahasa pemrograman Java. Program dibuat untuk mempelajari cara kerja berbagai struktur data, mulai dari Linked List, Queue, Stack, Binary Tree, hingga algoritma Sorting.

## Daftar Program

### 1. Single Linked List
**File:** `SingleLinkedList.java`

Struktur data yang setiap node-nya memiliki data dan satu pointer (`next`) untuk menunjuk ke node berikutnya.

Fitur:
- `tambah()` : Menambahkan data di bagian belakang.
- `hapusDepan()` : Menghapus data paling depan.
- `hapusBelakang()` : Menghapus data paling belakang.
- `hapusTengah()` : Menghapus data pada posisi tertentu.
- `tampilkan()` : Menampilkan seluruh data.

### 2. Double Linked List
**File:** `DoubleLinkedList.java`

Struktur data yang setiap node memiliki dua pointer, yaitu `next` untuk menunjuk ke node berikutnya dan `prev` untuk menunjuk ke node sebelumnya.

Fitur:
- `tambah()` : Menambahkan data di bagian belakang.
- `hapusDepan()` : Menghapus data paling depan.
- `hapusBelakang()` : Menghapus data paling belakang.
- `hapusTengah()` : Menghapus data pada posisi tertentu.
- `tampilkan()` : Menampilkan seluruh data.

### 3. Circular Linked List
**File:** `CircularLinkedList.java`

Struktur data yang node terakhirnya terhubung kembali ke node pertama (`head`), sehingga membentuk sebuah lingkaran.

Fitur:
- `tambah()` : Menambahkan data di bagian belakang.
- `hapusDepan()` : Menghapus data paling depan.
- `hapusBelakang()` : Menghapus data paling belakang.
- `hapusTengah()` : Menghapus data pada posisi tertentu.
- `tampilkan()` : Menampilkan seluruh data sampai kembali ke head.

### 4. Queue (Antrian)
**File:** `Main.java`

Program ini mengimplementasikan tiga jenis Queue menggunakan Linked List, yaitu Single, Double, dan Circular.

Fitur:
- `tambah()` : Menambahkan data ke bagian belakang antrian.
- `hapus()` : Menghapus data dari bagian depan antrian.
- `tampilkan()` : Menampilkan seluruh isi antrian.

### 5. Stack
**File:** `StackExtends.java`

Stack merupakan struktur data yang menggunakan prinsip LIFO (Last In, First Out), yaitu data yang terakhir dimasukkan akan menjadi data pertama yang dikeluarkan.

Program ini menggunakan konsep inheritance dengan mewarisi class `SingleLinkedList`.

Fitur:
- `push()` : Memasukkan data ke bagian atas tumpukan.
- `pop()` : Mengambil atau menghapus data paling atas.
- `peek()` : Melihat data paling atas tanpa menghapusnya.
- `tampilkan()` : Menampilkan isi tumpukan.

### 6. Binary Tree
**File:** `BinaryTree.java`

Binary Tree merupakan struktur data berbentuk pohon yang setiap node-nya memiliki maksimal dua anak, yaitu anak kiri (`left`) dan anak kanan (`right`).

Program ini menggunakan konsep Binary Search Tree (BST), yaitu data yang lebih kecil ditempatkan di sebelah kiri dan data yang lebih besar atau sama ditempatkan di sebelah kanan.

Fitur:
- `tambah()` : Menambahkan data ke dalam tree.
- `preorder()` : Menampilkan data dengan urutan Root, Left, Right.
- `inorder()` : Menampilkan data dengan urutan Left, Root, Right.
- `postorder()` : Menampilkan data dengan urutan Left, Right, Root.

### 7. Sorting
**File:** `Sorting.java`

Sorting merupakan proses mengurutkan data berdasarkan urutan tertentu. Program ini menggunakan enam algoritma pengurutan data.

Algoritma yang digunakan:
1. Bubble Sort
2. Quick Sort
3. Selection Sort
4. Insertion Sort
5. Shell Sort
6. Merge Sort

Program juga menghitung jumlah perbandingan dan pertukaran atau pergeseran data pada setiap algoritma, kemudian menampilkan hasilnya dalam bentuk tabel.

## Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Konsep: Struktur Data dan Algoritma
- IDE: NetBeans / IntelliJ IDEA / Visual Studio Code
- Jenis Program: Console Application

## Cara Menjalankan Program

1. Pastikan Java Development Kit (JDK) sudah terinstal.
2. Buka project menggunakan IDE atau terminal.
3. Simpan setiap file dengan nama sesuai nama class public.
4. Jalankan file sesuai program yang ingin dicoba.

Contoh menjalankan program melalui terminal:

```bash
javac SingleLinkedList.java
java SingleLinkedList
```

Untuk program lainnya, sesuaikan nama file dan class utama.

## Kesimpulan
Melalui program ini, dapat dipelajari berbagai jenis struktur data dan algoritma menggunakan Java. Setiap program menunjukkan cara mengelola data dengan metode yang berbeda, sehingga membantu memahami konsep penambahan, penghapusan, pewarisan class, traversal, dan pengurutan data.
