package com.example;

import java.util.Scanner;

public class Main {

    @SuppressWarnings("resource")
    public static void main(String[] args) {

        // Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        System.out.println("This program gives info about mixing paint colors.");
        System.out.println("To see a list of colors type: Colors");
        System.out.println();

        // loops until "quit" or "exit" is typed.
        while (true) {

            System.out.println("Please enter a color...");
            System.out.println("Or to exist type: Quit");

            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("quit") || input.equalsIgnoreCase("exit")) {
                System.out.println("Okay...");
                System.out.println("Goodbye!");
                break;
            }

            // input = colors, color, or list
            // outputs list of available colors
            if (input.equalsIgnoreCase("colors")
                    || input.equalsIgnoreCase("color")
                    || input.equalsIgnoreCase("list")) {

                System.out.println("The current available colors are:");

                for (Color c : Color.values()) {
                    System.out.println("-> " + c);
                }
                continue;
            }

            // for correct color choice
            try {
                Color color = Color.valueOf(normalize(input));

                System.out.println("The color " + color + " is a " + color.getCType() + " color.");
                System.out.println(color.getMix());
                System.out.println();

                // For any other input that is not a valid option.
            } catch (IllegalArgumentException e) {
                System.out.println("Hmmmm... That's not an available Color. Try typing \"Colors\" to see a list of available colors.");
                System.out.println();
            }
        }
    }

    private static String normalize(String input) {
        return input
                .trim()
                .toUpperCase();
    }
}
