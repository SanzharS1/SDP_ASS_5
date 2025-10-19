public abstract class MusicStreamDecorator implements MusicStream {
    protected MusicStream decoratedMusicStream;

    public MusicStreamDecorator(MusicStream decoratedMusicStream) {
        this.decoratedMusicStream = decoratedMusicStream;
    }

    public void play() {
        decoratedMusicStream.play();
    }

    public void stop() {
        decoratedMusicStream.stop();
    }

    public String getDescription() {
        return decoratedMusicStream.getDescription();
    }
}

