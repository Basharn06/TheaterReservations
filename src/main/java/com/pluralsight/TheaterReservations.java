package com.pluralsight;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask for name
        System.out.print("Please enter your name: ");
        String name = scanner.nextLine();

        // Split the name into parts (first and last)
        String[] names = name.split(" "); // names[0] = first, names[1] = last

        // Ask for date
        System.out.println("What date will you be coming (MM/dd/yyyy): ");
        String datein = scanner.nextLine();

        // Convert String to LocalDate
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate date = LocalDate.parse(datein, formatter);

        // Ask for number of tickets
        System.out.println("How many tickets would you like?");
        int tic = scanner.nextInt();


        if (tic > 1) {
            System.out.println(tic + " tickets reserved for " + date + " under " + rnames(names[0], names[1]));
        } else {
            System.out.println(tic + " ticket reserved for " + date + " under " + rnames(names[0], names[1]));
        }
    }


    public static String rnames(String first, String last) {
        return last + ", " + first;  // returns "Last, First"
    }
}
