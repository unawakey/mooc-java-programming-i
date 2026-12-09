
import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class RecipeSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("File to read: ");
        String fileName = scanner.nextLine();

        ArrayList<Recipe> recipes = new ArrayList<>();
        try (Scanner fileReadScanner = new Scanner(Paths.get(fileName))) {
            int part = 0;
            int recipeIndex = 0;
            String name = "";
            while (fileReadScanner.hasNextLine()) {
                String line = fileReadScanner.nextLine();
                if (line.isEmpty()) {
                    part = 0;
                    recipeIndex++;
                    continue;
                }
                // name
                if (part == 0) {
                    name = line;
                    part++;
                    continue;
                }
                // cooking time
                if (part == 1) {
                    recipes.add(new Recipe(name, Integer.valueOf(line)));
                    part++;
                    continue;
                }
                // ingredients
                if (part == 2) {
                    recipes.get(recipeIndex).addIngredient(line);
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

        System.out.println();
        System.out.println("Commands:\n" +
                "list - lists the recipes\n" +
                "stop - stops the program\n" +
                "find name - searches recipes by name\n" +
                "find cooking time - searches recipes by cooking time\n" +
                "find ingredient - searches recipes by ingredient\n");

        while (true) {
            System.out.print("Enter a command: ");
            String command = scanner.nextLine();

            if (command.equals("stop")) {
                break;
            }

            if (command.equals("list")) {
                System.out.println();
                System.out.println("Recipes:");
                for (Recipe recipe : recipes) {
                    System.out.println(recipe);
                }
            }

            if (command.equals("find name")) {
                System.out.print("Searched word: ");
                String word = scanner.nextLine();
                System.out.println();
                System.out.println("Recipes:");
                for (Recipe recipe : recipes) {
                    if (recipe.getName().contains(word)) {
                        System.out.println(recipe);
                    }
                }
            }

            if (command.equals("find cooking time")) {
                System.out.print("Max cooking time: ");
                int maxTime = Integer.valueOf(scanner.nextLine());
                System.out.println();
                System.out.println("Recipes");
                for (Recipe recipe : recipes) {
                    if (recipe.getCookingTime() <= maxTime) {
                        System.out.println(recipe);
                    }
                }
            }

            if (command.equals("find ingredient")) {
                System.out.print("Ingredient: ");
                String word = scanner.nextLine();
                System.out.println();
                System.out.println("Recipes");
                for (Recipe recipe : recipes) {
                    if (recipe.getIngredients().contains(word)) {
                        System.out.println(recipe);
                    }
                }
            }

            System.out.println();
        }
        scanner.close();
    }

}
