/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tvseriesapp_st10433882;

import java.util.Scanner;

public class TVSeriesApp_st10433882 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("LATEST SERIES - 2025");
        System.out.println("*******************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");

        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            showMenu(scanner);
        } else {
            Series.ExitSeriesApplication();
        }

        scanner.close();
    }

    public static void showMenu(Scanner scanner) {
        int option = 0;

        while (option != 6) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter option: ");

            option = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (option) {
                case 1 -> Series.CaptureSeries(scanner);
                case 2 -> Series.SearchSeries(scanner);
                case 3 -> Series.UpdateSeries(scanner);
                case 4 -> Series.DeleteSeries(scanner);
                case 5 -> Series.SeriesReport();
                case 6 -> Series.ExitSeriesApplication();
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}
