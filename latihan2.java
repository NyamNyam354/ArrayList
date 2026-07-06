import java.util.*;
public class latihan2 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Integer> arrList = new ArrayList<>();

    //input
    static void input() {
        System.out.print("Masukkan Jumlah Buku yang Dipinjam: ");
        int jml = sc.nextInt();

        for (int i = 0; i < jml; i++) {
            System.out.print("Masukkan hari telat untuk buku ke-" + (i+1) + ": ");
            arrList.add(sc.nextInt());
        }

    }


    //func hitung denda (hari telat per buku x 1000)
    //3 hari x 1000 = 3000
    static int hitungDenda() {
        int total = 0;
        for (int i = 0; i < arrList.size(); i++) {
            total = arrList.get(i) * 1000;
        }
        return total;
    }

    //func hitung total denda (hari telat semua buku)
    //buku 1 : 2hr, buku 2 : 2hr >> total 4hr x 1000
    //4 hari (2 buku) = 4000

    static int hitungTotalDenda() {
        int total = 0;
        for (Integer hari : arrList) {
            total += hari;
        }
        total = total * 1000;
        return total;
    }
    
    //proc output --> data hari telat, total denda
    
    static void output () {
        System.out.println("Jumlah Buku = " + arrList);
        System.out.println("Total Per Buku = " + hitungDenda());
        System.out.println("Total Semua Denda = " + hitungTotalDenda());
    }
    public static void main(String[] args) {
        input();
        output();    
        }
}
