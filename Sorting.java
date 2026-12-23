import java.util.Arrays;

public class Sorting {

    static long perbandingan = 0;   // total perbandingan
    static long pertukaran = 0;     // total pertukaran / pergeseran

    static void reset() {
        perbandingan = 0;
        pertukaran = 0;
    }

    // mencetak satu langkah beserta hitungan sementara
    static void langkah(String judul, int[] arr) {
        System.out.println(judul + " : " + Arrays.toString(arr)
                + "   (banding=" + perbandingan + ", tukar=" + pertukaran + ")");
    }

    // ---------- 1. BUBBLE SORT ----------
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean adaTukar = false;

            for (int j = 0; j < n - 1 - i; j++) {
                perbandingan++;
                if (arr[j] > arr[j + 1]) {
                    int sementara = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = sementara;
                    pertukaran++;
                    adaTukar = true;
                }
            }

            langkah("Putaran " + (i + 1), arr);

            if (!adaTukar) break;   // tidak ada tukar = sudah urut
        }
    }

    // ---------- 2. QUICK SORT ----------
    static void quickSort(int[] arr, int bawah, int atas) {
        if (bawah < atas) {
            int p = partisi(arr, bawah, atas);
            quickSort(arr, bawah, p - 1);
            quickSort(arr, p + 1, atas);
        }
    }

    static int partisi(int[] arr, int bawah, int atas) {
        int poros = arr[atas];       // pivot = elemen paling kanan
        int i = bawah - 1;

        for (int j = bawah; j < atas; j++) {
            perbandingan++;
            if (arr[j] <= poros) {
                i++;
                if (i != j) {
                    int sementara = arr[i];
                    arr[i] = arr[j];
                    arr[j] = sementara;
                    pertukaran++;
                }
            }
        }

        if (i + 1 != atas) {         // pivot dipindah ke posisi akhirnya
            int sementara = arr[i + 1];
            arr[i + 1] = arr[atas];
            arr[atas] = sementara;
            pertukaran++;
        }

        langkah("Pivot " + poros, arr);
        return i + 1;
    }

    // ---------- 3. SELECTION SORT ----------
    static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int indeksMin = i;

            for (int j = i + 1; j < n; j++) {
                perbandingan++;
                if (arr[j] < arr[indeksMin]) {
                    indeksMin = j;
                }
            }

            if (indeksMin != i) {
                int sementara = arr[indeksMin];
                arr[indeksMin] = arr[i];
                arr[i] = sementara;
                pertukaran++;
            }

            langkah("Langkah " + (i + 1), arr);
        }
    }

    // ---------- 4. INSERTION SORT (pertukaran = jumlah geseran) ----------
    static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int kunci = arr[i];
            int j = i - 1;

            while (j >= 0) {
                perbandingan++;
                if (arr[j] > kunci) {
                    arr[j + 1] = arr[j];
                    pertukaran++;
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = kunci;

            langkah("Langkah " + i, arr);
        }
    }

    // ---------- 5. SHELL SORT (pertukaran = jumlah geseran) ----------
    static void shellSort(int[] arr) {
        int n = arr.length;
        for (int jarak = n / 2; jarak > 0; jarak /= 2) {

            for (int i = jarak; i < n; i++) {
                int sementara = arr[i];
                int j = i;

                while (j >= jarak) {
                    perbandingan++;
                    if (arr[j - jarak] > sementara) {
                        arr[j] = arr[j - jarak];
                        pertukaran++;
                        j -= jarak;
                    } else {
                        break;
                    }
                }
                arr[j] = sementara;
            }

            langkah("Jarak " + jarak, arr);
        }
    }

    // ---------- 6. MERGE SORT (pertukaran = jumlah data yang ditulis) ----------
    static void mergeSort(int[] arr, int kiri, int kanan) {
        if (kiri < kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            mergeSort(arr, kiri, tengah);
            mergeSort(arr, tengah + 1, kanan);
            gabungkan(arr, kiri, tengah, kanan);
        }
    }

    static void gabungkan(int[] arr, int kiri, int tengah, int kanan) {
        int ukuranKiri = tengah - kiri + 1;
        int ukuranKanan = kanan - tengah;

        int[] bagKiri = new int[ukuranKiri];
        int[] bagKanan = new int[ukuranKanan];

        for (int x = 0; x < ukuranKiri; x++)
            bagKiri[x] = arr[kiri + x];
        for (int y = 0; y < ukuranKanan; y++)
            bagKanan[y] = arr[tengah + 1 + y];

        int i = 0, j = 0, k = kiri;

        while (i < ukuranKiri && j < ukuranKanan) {
            perbandingan++;
            if (bagKiri[i] <= bagKanan[j]) {
                arr[k] = bagKiri[i];
                i++;
            } else {
                arr[k] = bagKanan[j];
                j++;
            }
            pertukaran++;
            k++;
        }

        while (i < ukuranKiri) {
            arr[k] = bagKiri[i];
            pertukaran++;
            i++;
            k++;
        }

        while (j < ukuranKanan) {
            arr[k] = bagKanan[j];
            pertukaran++;
            j++;
            k++;
        }

        langkah("Gabung [" + kiri + ".." + kanan + "]",
                Arrays.copyOfRange(arr, kiri, kanan + 1));
    }

    // ---------- PROGRAM UTAMA ----------
    public static void main(String[] args) {
        int[] dataAwal = {64, 34, 25, 12, 22, 11, 90};

        String[] nama = {"Bubble Sort", "Quick Sort", "Selection Sort",
                         "Insertion Sort", "Shell Sort", "Merge Sort"};
        long[] hasilBanding = new long[6];
        long[] hasilTukar = new long[6];

        System.out.println("Data Awal: " + Arrays.toString(dataAwal));

        // 1. Bubble
        System.out.println("\n=== 1. BUBBLE SORT ===");
        int[] a = dataAwal.clone();
        reset();
        bubbleSort(a);
        hasilBanding[0] = perbandingan;
        hasilTukar[0] = pertukaran;

        // 2. Quick
        System.out.println("\n=== 2. QUICK SORT ===");
        a = dataAwal.clone();
        reset();
        quickSort(a, 0, a.length - 1);
        hasilBanding[1] = perbandingan;
        hasilTukar[1] = pertukaran;

        // 3. Selection
        System.out.println("\n=== 3. SELECTION SORT ===");
        a = dataAwal.clone();
        reset();
        selectionSort(a);
        hasilBanding[2] = perbandingan;
        hasilTukar[2] = pertukaran;

        // 4. Insertion
        System.out.println("\n=== 4. INSERTION SORT ===");
        a = dataAwal.clone();
        reset();
        insertionSort(a);
        hasilBanding[3] = perbandingan;
        hasilTukar[3] = pertukaran;

        // 5. Shell
        System.out.println("\n=== 5. SHELL SORT ===");
        a = dataAwal.clone();
        reset();
        shellSort(a);
        hasilBanding[4] = perbandingan;
        hasilTukar[4] = pertukaran;

        // 6. Merge
        System.out.println("\n=== 6. MERGE SORT ===");
        a = dataAwal.clone();
        reset();
        mergeSort(a, 0, a.length - 1);
        hasilBanding[5] = perbandingan;
        hasilTukar[5] = pertukaran;

        // ----- TABEL TOTAL -----
        System.out.println("\n=== TOTAL AKHIR ===");
        System.out.printf("%-18s | %-11s | %-10s%n", "Metode", "Perbandingan", "Pertukaran");
        System.out.println("-------------------+-------------+-----------");
        for (int i = 0; i < 6; i++) {
            System.out.printf("%-18s | %11d | %10d%n", nama[i], hasilBanding[i], hasilTukar[i]);
        }
    }
}