package ch.bzz;
import java.util.Scanner;

public class LibraryAppMain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.print("> "); // Eingabeaufforderung
            String input = scanner.nextLine().trim();

            switch (input.toLowerCase()) {
                case "quit":
                    running = false;
                    System.out.println("Programm beendet.");
                    break;
                case "help":
                    System.out.println("Verfügbare Befehle: help, quit");
                    break;
                default:
                    System.out.println("Befehl nicht erkannt: " + input);
                    break;
            }
        }

        scanner.close();
    }
}
