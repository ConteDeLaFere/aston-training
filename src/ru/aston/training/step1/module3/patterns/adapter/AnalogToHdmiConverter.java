package ru.aston.training.step1.module3.patterns.adapter;

public class AnalogToHdmiConverter implements HDMI {

    private final AnalogDevice analogDevice;

    public AnalogToHdmiConverter(AnalogDevice analogDevice) {
        this.analogDevice = analogDevice;
    }

    @Override
    public void playDigitalVideo(String digitalData) {
        System.out.println("Digital data: " + digitalData);

        String convertedToAnalog = digitalData
                .replace("0", "LowVoltage ")
                .replace("1", "HighVoltage ");

        System.out.println("Converted to Analog: " + convertedToAnalog);

        analogDevice.playAnalogVideo(convertedToAnalog);
    }
}
