package ru.aston.training.step1.module3.patterns.proxy;

public record Music(String name, String singer) {

    @Override
    public String toString() {
        return "Music: " + name + " by " + singer;
    }
}
