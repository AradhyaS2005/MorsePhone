package com.morse;

import java.util.Scanner;

import com.morse.service.MorseService;
 
// D:\MorsePhone
// mvn clean compile
// mvn exec:java - to run 

public class Main {
    public static void main(String[] args) {
        MorseService service = new MorseService();
        
        Scanner scanner =  new Scanner(System.in);

        while(true) {
            System.out.println("\n====Morse Phone=====");
            System.out.println("1. Encode text to Morse");
            System.out.println("2. Decode Morse to text");
            System.out.println("3. Play Morse through speaker");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch(choice) {
                case "1" -> {
                    System.out.print("\nEnter text: ");
                    String text = scanner.nextLine();

                    try {
                        String morse = service.encode(text);
                        System.out.println("Morse: " + morse);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                
                case "2" -> { 
                    System.out.print("\nEnter Morse: ");
                    String morseInput = scanner.nextLine();
                    
                    String decoded = service.decode(morseInput);
                    System.out.println("Text: " + decoded);
                }
                
                case "3" -> {
                    System.out.print("\nEnter text to play: ");
                    String audioText = scanner.nextLine();

                    try {
                        System.out.println("Playing Morse...");
                        service.play(audioText);
                        System.out.println("Done.");       
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }

                case "4" -> {
                    System.out.println("\nGoodbye!");
                    scanner.close();
                    return;
                }
                    
                default -> System.out.println("\nInvalid choice. Please try again.");   
            } 
        }
    }
}