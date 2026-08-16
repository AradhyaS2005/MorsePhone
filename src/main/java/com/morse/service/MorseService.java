package com.morse.service;

import com.morse.audio.MorseAudioPlayer;
import com.morse.decoder.MorseDecoder;
import com.morse.encoder.MorseEncoder;
import com.morse.model.MorseDictionary;

public class MorseService {

    private final MorseEncoder encoder;
    private final MorseDecoder decoder;
    private final MorseAudioPlayer audioPlayer;

    public MorseService() {
        MorseDictionary dictionary = new MorseDictionary();

        this.encoder = new MorseEncoder(dictionary);
        this.decoder = new MorseDecoder(dictionary);
        this.audioPlayer = new MorseAudioPlayer();
    }

    public String encode(String text) {
        return encoder.encode(text);
    }

    public String decode(String morse) {
        return decoder.decode(morse);
    }

    public void play(String text) {
        String morse = encode(text);
        audioPlayer.play(morse);
    }
}