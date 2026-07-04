public class Main1 {
    public static void main(String[] args) {
//        int umur = hitungUmur(2006);
//        System.out.println("Umur: " + umur);
//
//        double total = hitungTotalHarga(25000.0, 3);
//        System.out.println("Total harga: " + total);
//    }
//    static int hitungUmur(int tahunLahir){
//        return 2026 - tahunLahir;
//    }
//    static double hitungTotalHarga(double harga, int jumlah){
//        return harga * jumlah;
//    }
        System.out.println(kategoriUmur(15));
        System.out.println(isGenap(4));
    }
    static String kategoriUmur(int umur){
        if(umur >= 0 && umur <= 12){
            return "Anak-anak";
        } else if (umur >= 13 && umur <= 17) {
            return "Remaja";
        } else if (umur >= 18){
            return "Dewasa";
        } else {
            return "Umur tidak valid";
        }
    }
    static boolean isGenap(int angka){
        if (angka % 2 ==0){
            return true;
        } else {
            return false;
        }
    }
}