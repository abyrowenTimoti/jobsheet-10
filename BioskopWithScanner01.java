import java.util.Scanner;

public class BioskopWithScanner01 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String[][] penonton = new String[4][2];
    String nama, next;
    int baris, kolom, menu;
    do {

      System.out.println("Menu 1 : Input data penonton");
      System.out.println("Menu 2 : Tampilkan daftar penonton");
      System.out.println("Menu 3 : Exit");
      System.out.print("Pilih menu (1-3): ");
      menu = sc.nextInt();
      sc.nextLine();

      switch (menu) {
        case 1:
          System.out.print("Masukkan nama: ");
          nama = sc.nextLine();
          System.out.print("Masukkan baris: ");
          baris = sc.nextInt();
          System.out.print("Masukkan kolom: ");
          kolom = sc.nextInt();
          sc.nextLine();

          if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
            System.out.println("Nomor baris atau kolom tidak tersedia. coba lagi.");
          } else {
            if (penonton[baris - 1][kolom - 1] == null) {
              penonton[baris - 1][kolom - 1] = nama;
              System.out.println("Data penonton dimasukkan.");
            } else {
              System.out.println("Kursi sudah ditempati oleh " + penonton[baris - 1][kolom - 1]);
            }
          }
          break;
        case 2:
          for (int i = 0; i < penonton.length; i++) {
            for (int j = 0; j < penonton[i].length; j++) {
              String isi = (penonton[i][j] == null) ? "***" : penonton[i][j];
              System.out
                  .println("penonton pada baris ke- " + (i + 1) + " dan kolon ke-" + (j + 1) + " adalah : " + isi);
            }
          }
          break;
        default:
          break;
      }
    } while (menu != 3);
  }
}
