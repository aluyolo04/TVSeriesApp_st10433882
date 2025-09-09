/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tvseriesapp_st10433882;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    static ArrayList<SeriesModel> seriesList = new ArrayList<>();

    // 1. Capture
    public static void CaptureSeries(Scanner scanner) {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("***************************");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        // Validate age restriction
        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            try {
                int ageNum = Integer.parseInt(age);
                if (ageNum >= 2 && ageNum <= 18) {
                    break;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered a non-numeric series age!!!");
            }
        }

        System.out.print("Enter the number of episodes: ");
        String episodes = scanner.nextLine();

        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);

        System.out.println("Series processed successfully!!!");
    }

    // 2. Search
    public static void SearchSeries(Scanner scanner) {
        System.out.println("\nSEARCH SERIES");
        System.out.println("***************************");

        System.out.print("Enter the series id: ");
        String searchId = scanner.nextLine();

        boolean found = false;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(searchId)) {
                System.out.println("Series found:");
                System.out.println("SERIES ID: " + s.SeriesId);
                System.out.println("SERIES NAME: " + s.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Error: No series found with ID " + searchId);
        }
    }

    // 3. Update
    public static void UpdateSeries(Scanner scanner) {
        System.out.println("\nUPDATE SERIES");
        System.out.println("***************************");

        System.out.print("Enter the series id to update: ");
        String updateId = scanner.nextLine();

        boolean found = false;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(updateId)) {
                found = true;

                System.out.print("Enter the series name: ");
                s.SeriesName = scanner.nextLine();

                // Validate age restriction
                String age;
                while (true) {
                    System.out.print("Enter the age restriction: ");
                    age = scanner.nextLine();
                    try {
                        int ageNum = Integer.parseInt(age);
                        if (ageNum >= 2 && ageNum <= 18) {
                            s.SeriesAge = age;
                            break;
                        } else {
                            System.out.println("You have entered an incorrect series age!!!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("You have entered a non-numeric series age!!!");
                    }
                }

                System.out.print("Enter the number of episodes: ");
                s.SeriesNumberOfEpisodes = scanner.nextLine();

                System.out.println("Series updated successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Error: No series found with ID " + updateId);
        }
    }

    // 4. Delete
    public static void DeleteSeries(Scanner scanner) {
        System.out.println("\nDELETE SERIES");
        System.out.println("***************************");

        System.out.print("Enter the series id to delete: ");
        String deleteId = scanner.nextLine();

        SeriesModel seriesToDelete = null;

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(deleteId)) {
                seriesToDelete = s;
                break;
            }
        }

        if (seriesToDelete != null) {
            System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
            String confirm = scanner.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                seriesList.remove(seriesToDelete);
                System.out.println("-----------------------------------");
                System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
                System.out.println("-----------------------------------");
            } else {
                System.out.println("Delete cancelled.");
            }
        } else {
            System.out.println("Error: No series found with ID " + deleteId);
        }
    }

    // 5. Report
    public static void SeriesReport() {
        System.out.println("\nSERIES REPORT - 2025");
        System.out.println("***************************");

        if (seriesList.isEmpty()) {
            System.out.println("No series found.");
        } else {
            int count = 1;
            for (SeriesModel s : seriesList) {
                System.out.println("Series " + count);
                System.out.println("===================================");
                System.out.println("SERIES ID: " + s.SeriesId);
                System.out.println("SERIES NAME: " + s.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
                System.out.println("===================================");
                count++;
            }
        }
    }

    // 6. Exit
    public static void ExitSeriesApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }
}
