package ru.aston.training.step1.module3.patterns.proxy;


import java.util.HashSet;
import java.util.Set;

public class ProxyMusicDownloader implements MusicDownloader {

    private RealMusicDownloader downloader;
    private final Set<Music> cache = new HashSet<>();

    @Override
    public void download(Music music) {
        if (cache.contains(music)) {
            System.out.println("Music " + music + " is already in the cache");
        } else {
            if (downloader == null) {
                downloader = new RealMusicDownloader();
            }
            downloader.download(music);
            cache.add(music);
        }
    }
}
