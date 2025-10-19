public class MusicLibraryFacade {
    private MusicStream basicStream;

    public MusicLibraryFacade() {
        basicStream = new BasicMusicStream();
    }

    public MusicStream getBasicMusicStream() {
        return basicStream;
    }

    public MusicStream getMusicStreamWithBassBoost() {
        return new BassBoostDecorator(basicStream);
    }

    public MusicStream getMusicStreamWithReverb() {
        return new ReverbDecorator(basicStream);
    }

    public MusicStream getMusicStreamWithBassBoostAndReverb() {
        MusicStream stream = new BassBoostDecorator(basicStream);
        return new ReverbDecorator(stream);
    }
}
