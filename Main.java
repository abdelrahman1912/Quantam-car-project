package n2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CarFactory factory = new CarFactory();
        Car car = null;

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Create Car");
            System.out.println("2 - Replace Engine");
            System.out.println("3 - Start");
            System.out.println("4 - Accelerate");
            System.out.println("5 - Brake");
            System.out.println("6 - Stop");
            System.out.println("7 - Exit");
            System.out.print("Choose option: ");

            int option = scanner.nextInt();

            if (option == 7) {
                System.out.println("Exiting...");
                break;
            }

            // لو مفيش عربية
            if (car == null && option != 1) {
                System.out.println("Create a car first!");
                continue;
            }

            switch (option) {

                case 1:
                    System.out.println("Choose engine type:");
                    System.out.println("1. Gas");
                    System.out.println("2. Electric");
                    System.out.println("3. Hybrid");

                    int choice = scanner.nextInt();

                    String engineType;

                    switch (choice) {
                        case 1:
                            engineType = "Gas";
                            break;
                        case 2:
                            engineType = "Electric";
                            break;
                        default:
                            engineType = "Hybrid";
                    }

                    car = factory.createCar("BMW", engineType);
                    System.out.println("Car created successfully!");
                    break;

                case 2:
                    System.out.println("Choose new engine:");
                    System.out.println("1. Gas");
                    System.out.println("2. Electric");
                    System.out.println("3. Hybrid");

                    int choice2 = scanner.nextInt();

                    String engineType2;

                    switch (choice2) {
                        case 1:
                            engineType2 = "Gas";
                            break;
                        case 2:
                            engineType2 = "Electric";
                            break;
                        default:
                            engineType2 = "Hybrid";
                    }

                    factory.replaceEngine(car, engineType2);
                    System.out.println("Engine replaced!");
                    break;

                case 3:
                    car.start();
                    break;

                case 4:
                    car.accelerate();
                    break;

                case 5:
                    car.brake();
                    break;

                case 6:
                    car.stop();
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }

        scanner.close();
    }
}