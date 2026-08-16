package com.morse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.morse.decoder.MorseDecoder;
import com.morse.model.MorseDictionary;

public class MorseDecoderTest {

    private MorseDecoder decoder;

    @BeforeEach
    void setUp() {
        MorseDictionary dictionary = new MorseDictionary();
        decoder = new MorseDecoder(dictionary);
    }

    @Test
    void shouldDecodeHello() {

        String result = decoder.decode(
            ".... . .-.. .-.. ---"
        );

        assertEquals("HELLO", result);
    }

    @Test
    void shouldDecodeMultipleWords() {

        String result = decoder.decode(
            ".... . .-.. .-.. --- / .-- --- .-. .-.. -.."
        );

        assertEquals("HELLO WORLD", result);
    }

    @Test
    void shouldDecodeNumbers() {

        String result = decoder.decode(
            ".---- ..--- ...--"
        );

        assertEquals("123", result);
    }

    @Test
    void shouldDecodePunctuation() {

        String result = decoder.decode(
            ".... . .-.. .-.. --- -.-.--"
        );

        assertEquals("HELLO!", result);
    }
}