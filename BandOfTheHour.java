package Midterm;

import java.util.Scanner;

// The BandCoordinator class is responsible for organizing the lineup of a band.
public class BandOfTheHour {
    // Constants defining the maximum rows and positions in a row
    private static final int MAX_BAND_ROWS = 10;
    private static final int MAX_BAND_POSITIONS = 8;
    // 2D array to hold the weights of musicians at each position
    private double[][] bandPositions;
    // Array to keep track of the number of positions filled in each row
    private int[] musiciansPerRow;
    // Scanner object for input operations
    private Scanner keyboard;

    // Main method - entry point of the program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Band of the Hour Organizer");
        System.out.println("--------------------------------");
        System.out.print("Please enter the number of rows for the band: ");
        int rows = scanner.nextInt();
        // Validate the input for the number of rows.
        while (rows <= 0 || rows > MAX_BAND_ROWS) {
            System.out.println("ERROR: Number of rows is out of accepted range. Please try again:");
            rows = scanner.nextInt();
        }
        // Create an instance of the class and manage the band.
        BandOfTheHour coordinator = new BandOfTheHour(rows);
        coordinator.manageBand();
    }

    // Constructor to initialize the band positions and row details
    public BandOfTheHour(int rowCount) {
        bandPositions = new double[MAX_BAND_ROWS][MAX_BAND_POSITIONS];
        musiciansPerRow = new int[MAX_BAND_ROWS];
        keyboard = new Scanner(System.in);
        // Initialize the number of positions in each row.
        for (int i = 0; i < rowCount; i++) {
            System.out.printf("Enter the number of positions in row %c: ", 'A' +i);
            int positions = keyboard.nextInt();
            // Validate the input for the number of positions.
            while (positions <= 0 || positions > MAX_BAND_POSITIONS) {
                System.out.println("ERROR: Number of positions is out of accepted range. Please try again:");
                positions = keyboard.nextInt();
            }
            musiciansPerRow[i] = positions;
        }
    }

    // Method to display the current assignments of musicians in the band
    private void displayAssignments() {
        for (int i = 0; i < bandPositions.length; i++) {
            if (musiciansPerRow[i] == 0) continue;
            double totalWeight = 0;
            System.out.print("Row " + (i + 1) + ": ");
            for (int j = 0; j < musiciansPerRow[i]; j++) {
                System.out.printf("%6.1f ", bandPositions[i][j]);
                totalWeight += bandPositions[i][j];
            }
            double avgWeight = totalWeight / musiciansPerRow[i];
            System.out.printf(" [%6.1f, %6.1f]%n", totalWeight, avgWeight);
        }
    }

    // Method to add a musician to a specific position
    private void placeMusician() {
        int rowLetter = -1;
        while (rowLetter < 0 || rowLetter >= MAX_BAND_ROWS) {
            System.out.println("Enter the row letter:");
            char row = keyboard.next().toUpperCase().charAt(0);
            rowLetter = row - 'A';
            if (row >= 0 && row < MAX_BAND_ROWS && musiciansPerRow[row] > 0) {
                break;
            }
            System.out.println("ERROR: Invalid row, please retry.");
        }
        // Get and validate the position number.
        System.out.println("Enter the position number (1 to " + musiciansPerRow[rowLetter] + "):");
        int position = keyboard.nextInt() - 1;
        while (position < 0 || position >= musiciansPerRow[rowLetter]) {
            System.out.println("ERROR: Invalid position/ out of range, please retry.");
            position = keyboard.nextInt() - 1;
        }
        // Check if the position is already occupied.
        if (bandPositions[rowLetter][position] > 0) {
            System.out.println("ERROR: There's currently a musician at that position.");
            return;
        }
        // Get and validate the musician's weight.
        System.out.println("Enter the musician's weight (45.0 to 200.0):");
        double weight = keyboard.nextDouble();
        while (weight < 45.0 || weight > 200.0) {
            System.out.println("ERROR: Weight is out of acceptable range. Please retry:");
            weight = keyboard.nextDouble();
        }
        double totalWeightForRow = calculateRowWeight(rowLetter);
        if (totalWeightForRow + weight > musiciansPerRow[rowLetter] * 100) {
            System.out.println("ERROR: Adding this musician would exceed the weight limit for the row.");
            return;
        }

        bandPositions[rowLetter][position] = weight;
        System.out.println("******Musician placed successfully.");
    }

    // Method to calculate the total weight of musicians in a row
    private double calculateRowWeight(int row) {
        double total = 0;
        for (int i = 0; i < musiciansPerRow[row]; i++) {
            total += bandPositions[row][i];
        }
        return total;
    }

    // Method to remove a musician from a specific position
    private void removeMusician() {
        System.out.println("Enter the row letter:");
        int row = keyboard.nextInt() - 1;

        if (row < 0 || row >= MAX_BAND_ROWS || musiciansPerRow[row] == 0) {
            System.out.println("ERROR: Invalid row, please retry.");
            return;
        }

        System.out.println("Enter the position number (1 to " + musiciansPerRow[row] + "):");
        int position = keyboard.nextInt() - 1;
        if (position < 0 || position >= musiciansPerRow[row] || bandPositions[row][position] == 0) {
            System.out.println("ERROR: Invalid position or no musician to remove, please try again.");
            return;
        }

        // Removing the musician by setting the weight to 0
        bandPositions[row][position] = 0.0;
        System.out.println("******Musician removed successfully.");
    }

    // Method to manage the band by allowing the user to add, remove, or display musicians
    public void manageBand() {
        String userChoice;
        do {
            System.out.println("(A)dd a musician, (R)emove a musician, (P)rint, E(X)it:");
            userChoice = keyboard.next().toUpperCase();

            switch (userChoice) {
                case "A":
                    placeMusician();
                    break;
                case "R":
                    removeMusician();
                    break;
                case "P":
                    displayAssignments();
                    break;
                case "X":
                    System.out.println("Exiting the Symphony Organizer.");
                    break;
                default:
                    System.out.println("ERROR: Invalid option, please try again.");
            }
        } while (!userChoice.equals("E"));
    }
}
