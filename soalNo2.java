import java.util.Scanner; 

public class soalNo2 {
    public static void main(String[] args) {
        Scanner inputbulan = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.println("masukkan bulan : "); // Menampilkan pesan yang di masukkan sama orang
        String month = inputbulan.nextLine(); // Membaca input user dan menyimpannya ke variable month
        
        // Menggunakan switch untuk menentukan jumlah hari berdasarkan bulan
        switch(month) {
            case "september", "april", "juni", "november": // Bulan dengan 30 hari
                System.out.print("30 hari"); // Menampilkan "30 hari" jika bulan sesuai case
                break; 

            case "januari", "maret", "mei", "juli", "agustus", "oktober", "desember": // Bulan dengan 31 hari
                System.out.print("31 hari"); // Menampilkan "31 hari" jika bulan sesuai case
                break;

            case "februari":
                System.out.print("28 / 29 hari"); // Menampilkan jumlah hari Februari
                break;
        }
        inputbulan.close(); 
    }
}


