import java.util.Scanner;

public class Survei19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[10][6];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print("Responden ke-" + (i + 1) + ", pertanyaan ke-" + (j + 1) + ": ");
                survei[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n=== Rata-rata tiap pertanyaan ===");
        for (int j = 0; j < 6; j++) {
            int total = 0;
            for (int i = 0; i < 10; i++) {
                total += survei[i][j];
            }
            double rata = total / 10.0;
            System.out.println("Rata-rata pertanyaan ke-" + (j + 1) + " = " + rata);
        }

        System.out.println("\n=== Rata-rata tiap responden ===");
        for (int i = 0; i < 10; i++) {
            int total = 0;
            for (int j = 0; j < 6; j++) {
                total += survei[i][j];
            }
            double rata = total / 6.0;
            System.out.println("Rata-rata responden ke-" + (i + 1) + " = " + rata);
        }

        sc.close();
    }
}