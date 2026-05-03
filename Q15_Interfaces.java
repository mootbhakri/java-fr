import java.util.Scanner;
interface Playable {
    void play();
    void pause();
}
class MusicPlayer implements Playable {
    private String song;
    public MusicPlayer(String song) {
        this.song = song;
    }
    @Override
    public void play() {
        System.out.println("Music Player: Playing song - " + song);
    }
    @Override
    public void pause() {
        System.out.println("Music Player: Paused - " + song);
    }
}
class VideoPlayer implements Playable {
    private String video;
    public VideoPlayer(String video) {
        this.video = video;
    }
    @Override
    public void play() {
        System.out.println("Video Player: Playing video - " + video);
    }
    @Override
    public void pause() {
        System.out.println("Video Player: Paused - " + video);
    }
}
public class Q15_Interfaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter song name: ");
        String song = sc.nextLine();
        System.out.print("Enter video name: ");
        String video = sc.nextLine();
        MusicPlayer mp = new MusicPlayer(song);
        VideoPlayer vp = new VideoPlayer(video);
        System.out.println("\n--- Playable Demo ---");
        mp.play();
        mp.pause();
        vp.play();
        vp.pause();
        sc.close();
    }
}
