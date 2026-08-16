package com.morse;

import java.util.Scanner;

import com.morse.decoder.MorseDecoder;
import com.morse.encoder.MorseEncoder;
import com.morse.model.MorseDictionary;
 
// D:\MorsePhone
// mvn clean compile
// mvn exec:java - to run 

public class Main {
    public static void main(String[] args) {
        MorseDictionary dictionary = new MorseDictionary();

        MorseEncoder encoder = new MorseEncoder(dictionary);
        MorseDecoder decoder = new MorseDecoder(dictionary);
        
        Scanner scanner =  new Scanner(System.in);

        while(true) {
            System.out.println("\n====Morse Phone=====");
            System.out.println("1. Encode text to Morse");
            System.out.println("2. Decode Morse to text");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch(choice) {
                case "1" -> {
                    System.out.print("\nEnter text: ");
                    String text = scanner.nextLine();

                    try {
                        String morse = encoder.encode(text);
                        System.out.println("Morse: " + morse);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                
                case "2" -> { 
                    System.out.print("\nEnter Morse: ");
                    String morseInput = scanner.nextLine();
                    
                    String decoded = decoder.decode(morseInput);
                    System.out.println("Text: " + decoded);
                }

                case "3" -> {
                    System.out.println("\nGoodbye!");
                    scanner.close();
                    return;
                }
                    
                default -> System.out.println("\nInvalid choice. Please try again.");   
            } 
        }
    }
}