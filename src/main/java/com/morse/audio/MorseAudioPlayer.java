/* Standard Morse timing actually uses:

Dot = 1 unit
Dash = 3 units
Gap between symbols = 1 unit
Gap between letters = 3 units
Gap between words = 7 units*/

package com.morse.audio;

import javax.sound.sampled.AudioFormat; // defines what kind of sound we'r producing like
import javax.sound.sampled.AudioSystem; // provides access to the computer audio system
import javax.sound.sampled.SourceDataLine; // our connection to the speakers
                                           // java -> SourceDataLine -> speakers

public class MorseAudioPlayer {

    // sample rate - is number of snapshots taken in one second
    // machine turns the continous , plysical sound waves into digital data that computer can
    // store and playback and standard sample rate is 44 kilo herts
    private static final float SAMPLE_RATE = 44100;

    // higher pitch leads to beeping sound
    private static final int FREQUENCY = 800;

    private static final int DOT_DURATION = 400;
    private static final int DASH_DURATION = 1200;

    private static final int SYMBOL_GAP = 400;
    private static final int LETTER_GAP = 1200;
    private static final int WORD_GAP = 2800;

    public void play(String morse) {

        AudioFormat format =
                new AudioFormat(SAMPLE_RATE, 8, 1, true, false);
                // 8 bit audio, onne channel means mono tone audio
        try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {

            line.open(format);
            line.start();

            String[] words = morse.split(" / ", -1); // -1 means split with trailing spaces

            for (int wordIndex = 0; wordIndex < words.length; wordIndex++) {

                String[] letters = words[wordIndex].split(" ", -1); // -1 means split with trailing spaces

                for (int letterIndex = 0;
                     letterIndex < letters.length;
                     letterIndex++) {

                    String letter = letters[letterIndex];

                    for (int symbolIndex = 0;
                         symbolIndex < letter.length();
                         symbolIndex++) {

                        char symbol = letter.charAt(symbolIndex);

                        if (symbol == '.') {
                            playTone(line, DOT_DURATION);
                        } 
                        else if (symbol == '-') {
                            playTone(line, DASH_DURATION);
                        }

                        // Gap between symbols
                        if (symbolIndex < letter.length() - 1) {
                            sleep(SYMBOL_GAP);
                        }
                    }

                    // Gap between letters
                    if (letterIndex < letters.length - 1) {
                        sleep(LETTER_GAP);
                    }
                }

                // Gap between words
                if (wordIndex < words.length - 1) {
                    sleep(WORD_GAP);
                }
            }

            line.drain(); // lets all sound play then only next thing happens

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to play morse audio", e);
        }
    }

    private void playTone(SourceDataLine line, int duration) {

        int numberOfSamples =
                (int) (SAMPLE_RATE * duration / 1000); // here we divide by 1000 bcoz duration is in milli seconds , but
                                                        // sample rate in seconds

        byte[] buffer = new byte[numberOfSamples]; // contains actual audio data

        double period = SAMPLE_RATE / FREQUENCY; // how many samples make up one cycle
        

        // actual sound-generation algorithm -- generates a sine wave
    //-----------------------------------------------------//
        for (int i = 0; i < buffer.length; i++) {          //
                                                           //
            double angle =                                 //
                    2.0 * Math.PI * i / period;            //
                                                           //
            buffer[i] =                                    //
                    (byte) (Math.sin(angle) * 127);        //
        }                                                  //
    //-----------------------------------------------------//
        line.write(buffer, 0, buffer.length); // sending the sound the speaker
    }

    private void sleep(int milliseconds) {

        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}