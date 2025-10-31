import java.util.ArrayList;

public class codelab1 {
    public static void main(String[] args) {
        String[] nama = {"Adi", "Budi", "Cahyo", "Diana", "Eva"};
        ArrayList<String> namaTerpanjang = cariNamaTerpanjang(nama);
        System.out.println("Nama terpanjang adalah: " + namaTerpanjang);
        if (!namaTerpanjang.isEmpty()) {
            System.out.println("Panjang huruf: " + namaTerpanjang.get(0).length());
        }
    }
    // Method static agar bisa dipanggil di main
    public static ArrayList<String> cariNamaTerpanjang(String[] array) {
        ArrayList<String> hasil = new ArrayList<>();
        // Cari panjang maksimal
        int maxLength = array[0].length();
        for (String nama : array) {
            if (nama.length() > maxLength) {
                maxLength = nama.length();
            }
        }
        // Masukkan semua nama dengan panjang == maxLength
        for (String nama : array) {
            if (nama.length() == maxLength) {
                hasil.add(nama);
            }
        }
        return hasil;
    }
}
