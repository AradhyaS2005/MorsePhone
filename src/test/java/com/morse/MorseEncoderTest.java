package com.morse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.morse.encoder.MorseEncoder;
import com.morse.model.MorseDictionary;

public class MorseEncoderTest {

    private MorseEncoder encoder;

    @BeforeEach
    void setup() {
        MorseDictionary dictionary = new MorseDictionary();
        encoder = new MorseEncoder(dictionary);
    }

    @Test
    void shouldEncodeHello() {
        String result = encoder.encode("HELLO");

        assertEquals(".... . .-.. .-.. ---", result);
    }

    @Test
    void shouldEncodeSpaceBetweenWords() {
        String result = encoder.encode("HELLO WORLD");

        assertEquals(".... . .-.. .-.. --- / .-- --- .-. .-.. -..", result);
    }

    @Test
    void shouldEncodePunctuation() {
        String result = encoder.encode("HELLO!");

        assertEquals(
                ".... . .-.. .-.. --- -.-.--", result);
    }

    @Test
    void shouldRejectUnsupportedCharacters() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> encoder.encode("HELLO ₹")
        );

        assertEquals("Unsupported character: ₹", exception.getMessage());
    }
}
