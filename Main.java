public class Main {
    public static void main(String[] args) {
        MusicLibraryFacade musicLibrary = new MusicLibraryFacade();

        MusicStream basicStream = musicLibrary.getBasicMusicStream();
        System.out.println("Description: " + basicStream.getDescription());
        basicStream.play();
        basicStream.stop();

        MusicStream bassBoostedStream = musicLibrary.getMusicStreamWithBassBoost();
        System.out.println("Description: " + bassBoostedStream.getDescription());
        bassBoostedStream.play();
        bassBoostedStream.stop();

        MusicStream reverbStream = musicLibrary.getMusicStreamWithReverb();
        System.out.println("Description: " + reverbStream.getDescription());
        reverbStream.play();
        reverbStream.stop();

        MusicStream bassBoostReverbStream = musicLibrary.getMusicStreamWithBassBoostAndReverb();
        System.out.println("Description: " + bassBoostReverbStream.getDescription());
        bassBoostReverbStream.play();
        bassBoostReverbStream.stop();
    }
}
