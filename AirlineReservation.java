import java.util.Scanner;

public class AirlineReservationSystem {

    public static void seatInitialization(char[][] seats) {

        System.out.println("    A B   C D");

        for (int index = 0; index < seats.length; index++) {

            System.out.print((index + 1) + "   ");

            for (int count = 0; count < seats[index].length; count++) {

                System.out.print(seats[index][count] + " ");

                if (count == 1) {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        System.out.println();
    }

    public static void main(String[] args) {

        char[][] seats = new char[6][4];

        System.out.println("Airline Reservation System");
        System.out.println();

        for (int index = 0; index < seats.length; index++) {

            for (int count = 0; count < seats[index].length; count++) {

                seats[index][count] = 'O';
            }
        }

        seatInitialization(seats);

        Scanner input = new Scanner(System.in);

        System.out.print("Enter row number: ");
        int rowNumber = input.nextInt();

        System.out.print("Enter seat letter (A-D): ");
        char seatLetter = input.next().toUpperCase().charAt(0);

        seats[rowNumber - 1][seatLetter - 'A'] = 'X';

        System.out.println();
        System.out.println("Updated Seating Arrangement");
        System.out.println();

        seatInitialization(seats);

       
    }
}
