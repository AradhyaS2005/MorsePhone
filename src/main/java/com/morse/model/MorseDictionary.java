package com.morse.model;

import java.util.HashMap;
import java.util.Map;

public class MorseDictionary {
    private final Map<Character, String> charToMorse = new HashMap<>();
    private final Map<String, Character> morseToChar = new HashMap<>();

    public MorseDictionary() {
        initializeDictionary();
    }

    private void initializeDictionary() {
        add('A', ".-");
        add('B', "-...");
        add('C', "-.-.");
        add('D', "-..");
        add('E', ".");
        add('F', "..-.");
        add('G', "--.");
        add('H', "....");
        add('I', "..");
        add('J', ".---");
        add('K', "-.-");
        add('L', ".-..");
        add('M', "--");
        add('N', "-.");
        add('O', "---");
        add('P', ".--.");
        add('Q', "--.-");
        add('R', ".-.");
        add('S', "...");
        add('T', "-");
        add('U', "..-");
        add('V', "...-");
        add('W', ".--");
        add('X', "-..-");
        add('Y', "-.--");
        add('Z', "--..");

        add('1', ".----");
        add('2', "..---");
        add('3', "...--");
        add('4', "....-");
        add('5', ".....");
        add('6', "-....");
        add('7', "--...");
        add('8', "---..");
        add('9', "----.");
        add('0', "-----");

        add('.', ".-.-.-");
        add(',', "--..--");
        add('?', "..--..");
        add('!', "-.-.--");
        add('\'', ".----.");
        add('"', ".-..-.");
        add('(', "-.--.");
        add(')', "-.--.-");
        add('&', ".-...");
        add(':', "---...");
        add(';', "-.-.-.");
        add('/', "-..-.");
        add('-', "-....-");
        add('_', "..--.-");
        add('+', ".-.-.");
        add('=', "-...-");
        add('@', ".--.-.");
    
    }

    private void add(char character, String morse) {
        charToMorse.put(character, morse);
        morseToChar.put(morse, character);
    }

    public String getMorse(char character) {
        return charToMorse.get(Character.toUpperCase(character));
    }

    public Character getCharacter(String morse) {
        return morseToChar.get(morse);
    }
 }
