package Proxy;

import java.util.HashMap;
import java.util.Map;

public class ProxyVideoDownloader implements VideoDownloader {
    private final VideoDownloader realDownloader;
    private final Map<String, Boolean> cache = new HashMap<>();

    public ProxyVideoDownloader() {
        this.realDownloader = new RealVideoDownloader();
    }

    @Override
    public void downloadVideo(String videoId) {

        if (cache.containsKey(videoId)) {
            System.out.println("Возвращаем видео " + videoId + " из КЭША (моментально).");
        } else {

            realDownloader.downloadVideo(videoId);
            cache.put(videoId, true);
        }
    }
}
