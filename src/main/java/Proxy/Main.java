package Proxy;

public class Main {
    public static void main(String[] args) {
        VideoDownloader downloader = new ProxyVideoDownloader();

        downloader.downloadVideo("java-lessons-1");
        System.out.println("-------------------------------------");

        downloader.downloadVideo("java-lessons-1");
        System.out.println("-------------------------------------");

        downloader.downloadVideo("java-lesson-2");

    }
}
