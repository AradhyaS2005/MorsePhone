package com.morse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.morse.service.MorseService;

public class MorseServiceTest {

    private MorseService service;

    @BeforeEach
    void setUp() {
        service = new MorseService();
    }

    @Test
    void shouldEncodeText() {

        String result = service.encode("HELLO");

        assertEquals(
            ".... . .-.. .-.. ---",
            result
        );
    }

    @Test
    void shouldDecodeMorse() {

        String result = service.decode(
            ".... . .-.. .-.. ---"
        );

        assertEquals("HELLO", result);
    }

    @Test
    void shouldEncodeAndDecode() {

        String text = "HELLO WORLD";

        String morse = service.encode(text);
        String decoded = service.decode(morse);

        assertEquals(text, decoded);
    }

    @Test
    void shouldHandlePunctuation() {

        String text = "HELLO!";

        String morse = service.encode(text);
        String decoded = service.decode(morse);

        assertEquals(text, decoded);
    }

    @Test
    void shouldRejectUnsupportedCharacter() {

        assertThrows(
            IllegalArgumentException.class,
            () -> service.encode("HELLO ₹")
        );
    }
}