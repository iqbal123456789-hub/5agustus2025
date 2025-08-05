import java.util.Scanner;

public class belanjabarangiqbal {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("masukkan nama barang1");
        String NamaBarang1 = input.nextLine();
        System.out.println("masukkan harga barang1");
        double HargaBarang1 = input.nextDouble();

        System.out.println("masukkan nama barang");
        String NamaBarang2 = input.next();
        System.out.println("masukkan harga barang2");
        double HargaBarang2 = input.nextDouble();

        System.out.println("==========");
        System.out.println("NamaBarang"+NamaBarang1);
        System.out.println("harga barang"+HargaBarang1);

        System.out.println("NamaBarang"+NamaBarang2);
        System.out.println("harga barang"+HargaBarang2);


    }
    
}
