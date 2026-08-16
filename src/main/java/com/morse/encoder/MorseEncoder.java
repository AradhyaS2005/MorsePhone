package com.morse.encoder;

import com.morse.model.MorseDictionary;

public class MorseEncoder {
    private final MorseDictionary dictionary;

    public MorseEncoder(MorseDictionary dictionary) {
        this.dictionary = dictionary;
    }

    public String encode(String text) {
        StringBuilder result = new StringBuilder();

        text = text.toUpperCase();

        for(char character : text.toCharArray()) {
            if(character == ' ') {
                result.append("/ "); // Use '/' to represent space between words in Morse code
                continue;
            }
            
            String morse = dictionary.getMorse(character);

            if(morse == null) {
                throw new IllegalArgumentException(
                    "Unsupported character. " + character
                );
            }
            result.append(morse).append(" ");
        }
        return result.toString().trim();
    }
}