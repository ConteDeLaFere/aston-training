package ru.aston.training.step1.module3.patterns.proxy;

public class RealMusicDownloader implements MusicDownloader {

    @Override
    public void download(Music music) {
        System.out.println(music + "is downloading...");
    }
}
