interface Playable{
    public void play();
    public void pause();
}

class MusicPlayer implements Playable{
    @Override
    public void play() {
        System.out.println("music playing");
    }

    @Override
    public void pause(){
        System.out.println("music pause");
    }
}

class VideoPlayer implements Playable{
    @Override
    public void play(){
        System.out.println("video playing");
    }

    @Override
    public void pause(){
        System.out.println("video pause");
    }
}


public class InterfaceExample2 {
    public static void main(String[] args) {
        MusicPlayer musicPlayer = new MusicPlayer();
        VideoPlayer videoPlayer = new VideoPlayer();
        musicPlayer.play();
        videoPlayer.play();
        musicPlayer.pause();
        videoPlayer.pause();
    }

}
