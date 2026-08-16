package com.morse.decoder;

import com.morse.model.MorseDictionary;

public class MorseDecoder {
    private final MorseDictionary dictionary;

    public MorseDecoder(MorseDictionary dictionary) {
        this.dictionary = dictionary;
    }

    public String decode(String morse) {
        StringBuilder result = new StringBuilder();

        String[] words = morse.split("/"); // Split by '/' to get words
        for(int i = 0; i < words.length; i++) {
            String word = words[i].trim();
            if(!word.isEmpty()) {
                String[] characters = word.split(" ");

                for(String character : characters) {
                    Character decoded = dictionary.getCharacter(character);

                    if(decoded != null) {
                        result.append(decoded);
                    }
                }
            }
            if(i < words.length - 1) {
                result.append(" ");
            }
        }
        return result.toString();
    }
}
