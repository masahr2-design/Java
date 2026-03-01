import java.util.Scanner;

public class HelloWorld {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Miza[] mize = new Miza[3];

        for (int i = 0; i < 3; i++) {
            try {
                System.out.println("Vnos podatkov za mizo " + (i + 1));

                System.out.print("Material: ");
                String material = sc.nextLine();

                System.out.print("Število nog: ");
                int noge = sc.nextInt();

                System.out.print("Ali je zasedena? (true/false): ");
                boolean zasedena = sc.nextBoolean();
                sc.nextLine();

                mize[i] = new Miza(material, noge, zasedena);

            } catch (IllegalArgumentException e) {
                System.out.println("Napaka pri vnosu: " + e.getMessage());
                i--; // ponovi vnos za to mizo
            }
            System.out.println();
        }

        for (int i = 0; i < 3; i++) {
            try {
                System.out.println("Obdelava mize " + (i + 1));

                mize[i].preveriStabilnost();

                System.out.print("Ali želiš rezervirati mizo? (true/false): ");
                boolean rezerviraj = sc.nextBoolean();
                sc.nextLine();

                if (rezerviraj) {
                    mize[i].rezerviraj();
                }

            } catch (IllegalStateException e) {
                System.out.println("Napaka: " + e.getMessage());
            }

            System.out.println();
        }

        sc.close();
    }
}