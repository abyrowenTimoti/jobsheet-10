import java.util.Scanner;
public class Tugas01 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int data[][]=new int[10][6];
    int totalResponden[]= new int[10];
    int totalPertanyaan[]= new int[6];
    int totalSeluruh=0;
    double rataResponden[]= new double[10];
    double rataPertanyaan[]= new double[6];
    double rataSeluruh;

    for(int i=0; i<data.length; i++){
      System.out.println("Responden ke-"+ (i+1));
      for(int j=0; j<data[0].length; j++){
        System.out.print("Penilaian ke-"+(j+1)+" : ");
        data[i][j]=sc.nextInt();
        totalResponden[i]+=data[i][j];
        sc.nextLine();
      }
    }
      for(int j=0; j<data[0].length; j++){
        for(int k=0; k<data.length; k++){
          totalPertanyaan[j]+=data[k][j];
        }
      }
    for(int i=0; i<data[0].length; i++){
      totalSeluruh+=totalPertanyaan[i];
    }
    for(int i=0; i<data.length; i++){
      rataResponden[i]+=totalResponden[i]/6;
      System.out.println("Rata rata untuk responden ke-"+(i+1)+" : "+rataResponden[i]);
    }
    for(int i=0; i<data[0].length; i++){
      rataPertanyaan[i]=totalPertanyaan[i]/10;
      System.out.println("Rata rata untuk pertanyaan ke-"+(i+1)+" : "+rataPertanyaan[i]);
    }
    rataSeluruh=totalSeluruh/(data.length*data[0].length);
    System.out.println("Rata rata seluruh penilaian adalah : "+ rataSeluruh);
  }
}
