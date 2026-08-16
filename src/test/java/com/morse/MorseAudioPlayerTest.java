package com.morse;

import org.junit.jupiter.api.Test;

import com.morse.audio.MorseAudioPlayer;

public class MorseAudioPlayerTest {
     @Test
     void shouldPlayerMorseAudio() {
        MorseAudioPlayer player = new MorseAudioPlayer();
        player.play("... --- ...");
     }
}