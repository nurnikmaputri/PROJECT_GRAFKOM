import java.util.Scanner;

public class FinalProjectGrafika {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== FINAL PROJECT GRAFIKA =====");
            System.out.println("1. Midpoint");
            System.out.println("2. Translasi");
            System.out.println("3. Liang Barsky");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu : ");

            int pilih = input.nextInt();

            switch (pilih) {

                case 1:
                    midpoint(input);
                    break;

                case 2:
                    translasi(input);
                    break;

                case 3:
                    liangBarsky(input);
                    break;

                case 0:
                    System.exit(0);

                default:
                    System.out.println("Menu tidak tersedia");
            }
        }
    }

    // ==================================
    // MIDPOINT
    // ==================================
    static void midpoint(Scanner input) {

        System.out.println("\n=== MIDPOINT ===");

        System.out.print("x1 : ");
        int x1 = input.nextInt();

        System.out.print("y1 : ");
        int y1 = input.nextInt();

        System.out.print("x2 : ");
        int x2 = input.nextInt();

        System.out.print("y2 : ");
        int y2 = input.nextInt();

        System.out.println("\nINPUT");
        System.out.println("Titik Awal : (" + x1 + "," + y1 + ")");
        System.out.println("Titik Akhir: (" + x2 + "," + y2 + ")");

        System.out.println("\nPROSES");
        System.out.println("Perhitungan Algoritma Midpoint");

        int dx = x2 - x1;
        int dy = y2 - y1;

        int d = dy - (dx / 2);

        int x = x1;
        int y = y1;

        System.out.println("\nOUTPUT");
        System.out.println("Koordinat Garis:");

        while (x <= x2) {

            System.out.println("(" + x + "," + y + ")");

            if (d < 0) {
                d += dy;
            } else {
                d += (dy - dx);
                y++;
            }

            x++;
        }
    }

    // ==================================
    // TRANSLASI
    // ==================================
    static void translasi(Scanner input) {

        System.out.println("\n=== TRANSLASI ===");

        System.out.print("x : ");
        int x = input.nextInt();

        System.out.print("y : ");
        int y = input.nextInt();

        System.out.print("Tx : ");
        int tx = input.nextInt();

        System.out.print("Ty : ");
        int ty = input.nextInt();

        System.out.println("\nINPUT");
        System.out.println("Objek Awal : (" + x + "," + y + ")");
        System.out.println("Tx = " + tx);
        System.out.println("Ty = " + ty);

        System.out.println("\nPROSES");
        System.out.println("x' = x + Tx");
        System.out.println("y' = y + Ty");

        int xBaru = x + tx;
        int yBaru = y + ty;

        System.out.println("\nOUTPUT");
        System.out.println("Koordinat Baru : (" +
                xBaru + "," +
                yBaru + ")");
    }

    // ==================================
    // LIANG BARSKY
    // ==================================
    static void liangBarsky(Scanner input) {

        System.out.println("\n=== LIANG BARSKY ===");

        System.out.print("xmin : ");
        double xmin = input.nextDouble();

        System.out.print("ymin : ");
        double ymin = input.nextDouble();

        System.out.print("xmax : ");
        double xmax = input.nextDouble();

        System.out.print("ymax : ");
        double ymax = input.nextDouble();

        System.out.print("x1 : ");
        double x1 = input.nextDouble();

        System.out.print("y1 : ");
        double y1 = input.nextDouble();

        System.out.print("x2 : ");
        double x2 = input.nextDouble();

        System.out.print("y2 : ");
        double y2 = input.nextDouble();

        System.out.println("\nINPUT");
        System.out.println("Window :");
        System.out.println("(" + xmin + "," + ymin + ")");
        System.out.println("(" + xmax + "," + ymax + ")");

        System.out.println("Garis :");
        System.out.println("(" + x1 + "," + y1 + ")");
        System.out.println("(" + x2 + "," + y2 + ")");

        System.out.println("\nPROSES");
        System.out.println("Perhitungan Liang-Barsky");

        double dx = x2 - x1;
        double dy = y2 - y1;

        double[] p = {-dx, dx, -dy, dy};
        double[] q = {
                x1 - xmin,
                xmax - x1,
                y1 - ymin,
                ymax - y1
        };

        double u1 = 0.0;
        double u2 = 1.0;

        boolean visible = true;

        for (int i = 0; i < 4; i++) {

            if (p[i] == 0) {

                if (q[i] < 0) {
                    visible = false;
                    break;
                }

            } else {

                double r = q[i] / p[i];

                if (p[i] < 0)
                    u1 = Math.max(u1, r);
                else
                    u2 = Math.min(u2, r);
            }
        }

        if (!visible || u1 > u2) {

            System.out.println("\nOUTPUT");
            System.out.println("Garis berada di luar clipping");

        } else {

            double nx1 = x1 + u1 * dx;
            double ny1 = y1 + u1 * dy;

            double nx2 = x1 + u2 * dx;
            double ny2 = y1 + u2 * dy;

            System.out.println("\nOUTPUT");
            System.out.printf(
                    "Titik Clipping 1 = (%.2f , %.2f)\n",
                    nx1, ny1
            );

            System.out.printf(
                    "Titik Clipping 2 = (%.2f , %.2f)\n",
                    nx2, ny2
            );
        }
    }
}