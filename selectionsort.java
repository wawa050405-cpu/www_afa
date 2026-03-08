import java.util.Arrays;

public class selectionsort{

    public static void main(String[] args) {

        // Data awal
        int[] angka = {20, 15, 90, 13, 26};

        System.out.println("Awal: " + Arrays.toString(angka));

        // proses selection sort
        for (int i = 0; i < angka.length - 1; i++) {

            int indexTerkecil = i;

            // mencari angka paling kecil pada sisa array
            for (int j = i + 1; j < angka.length; j++) {
                if (angka[j] < angka[indexTerkecil]) {
                    indexTerkecil = j;
                }
            }

            // tukar posisi (swap)
            int sementara = angka[i];
            angka[i] = angka[indexTerkecil];
            angka[indexTerkecil] = sementara;

            // menampilkan hasil setiap iterasi
            System.out.println("Iterasi " + (i + 1) + ": " + Arrays.toString(angka));
        }
    }
}