
import java.util.Scanner;

public class mainProgram {

    public static void main(String[] args) {
        // NB! Do not create other scanner objects than the one below
        // if and when you create other classes, pass the scanner to them
        // as a parameter

        Scanner scanner = new Scanner(System.in);
        BirdDatabase birds = new BirdDatabase();

        while (true) {
            System.out.print("? ");
            String command = scanner.nextLine();

            if (command.equals("Quit")) {
                break;
            }

            if (command.equals("Add")) {
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Name in Latin: ");
                String latinName = scanner.nextLine();
                birds.add(name, latinName);
            }

            if (command.equals("Observation")) {
                System.out.print("Bird? ");
                String name = scanner.nextLine();
                boolean birdExists = birds.observe(name);
                if (!birdExists) {
                    System.out.println("Not a bird!");
                }
            }

            if (command.equals("All")) {
                System.out.println(birds.getAll());
            }

            if (command.equals("One")) {
                System.out.print("Bird? ");
                String name = scanner.nextLine();
                String bird = birds.getOne(name);
                if (bird != null) {
                    System.out.println(bird);
                } else
                    System.out.println("Not a bird!");
            }
        }
        scanner.close();
    }

}
