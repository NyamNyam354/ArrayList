/*
Minta input jumlah mahasiswa, lalu masukkan
nilai tiap mahasiswa ke dalam ArrayList. Hitung
dan ampilkan rata-rata nilainya.
*/
import java.util.*;
public class ArrayOfList {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Double> arrList  = new ArrayList<>();

    //Procedure Input
    static void procInput(){
        System.out.print("Masukkan Jumalh Mahasiswa: ");
        int jml = sc.nextInt();

        //for loop input arraylist
        for (int i = 0; i < jml; i++) {
            System.out.print("Input nilai ke-" + (i+1) + ": ");
            //menambahkan isi elemen --> add()
            //Cara 1

            // double n = sc.nextDouble();
            // arrList.add(n);

            // //Cara 2
            arrList.add(sc.nextDouble());
        }
    }
    //Fungsi 1: Hitung Total
    static double hitungTotal() {
        //hitung total/sum dari semua nilai mhs
        double total=0;
        
        //for each <-----------
        //mengulang data dari arraylist, disimpan dalam variabel
        //bisa digunakan untuk mengambil semua data arraylist
        for (Double nilaiMhs : arrList) {
            total += nilaiMhs;
        }


        //kalau pake fori <----------------
        // for (int i = 0; i < arrList.size(); i++) {
        //     total += arrList.get(i);
        // }
        return total;
    }

    //Fungsi 2: Rata-Rata Nilai
    static double rataNilai() {
        //rata rata = total / jumlah data
        double rata = hitungTotal() / arrList.size();
        return rata;
    }

    //Procedure Output
    static void output() {
        //cetak data arraylist(horizontal) --> 80,90,65,dst
        /*cetak vertikal pakai for: 
            1. Nilai = 80
            2. Nilai = 100        
        */
        System.out.println("Daftar Nilai Mahasiswa: " + arrList);
        System.out.println("Rata-rata Nilai: " + rataNilai());
    }


    public static void main(String[] args) {
        procInput();
        output();
    }
}