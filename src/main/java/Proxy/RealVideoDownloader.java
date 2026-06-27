package Proxy;

public class RealVideoDownloader implements VideoDownloader {
    @Override
    public void downloadVideo(String videoId) {
        System.out.println("Подключение к серверу и скачивание видео: " + videoId);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Видео " + videoId + " успешно скачано!");
    }
}
