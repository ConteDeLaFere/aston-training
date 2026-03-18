package ru.aston.training.step1.module3.patterns.adapter;

public class AnalogDevice {
    public void playAnalogVideo(String voltageSignal) {
        System.out.println("Screen works from signal: " + voltageSignal);
    }
}
