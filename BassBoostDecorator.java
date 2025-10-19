public class BassBoostDecorator extends MusicStreamDecorator {
    public BassBoostDecorator(MusicStream decoratedMusicStream) {
        super(decoratedMusicStream);
    }

    @Override
    public void play() {
        super.play();
        System.out.println("Applying bass boost effect.");
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", with bass boost";
    }
}

