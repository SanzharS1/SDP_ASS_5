public class ReverbDecorator extends MusicStreamDecorator {
    public ReverbDecorator(MusicStream decoratedMusicStream) {
        super(decoratedMusicStream);
    }

    @Override
    public void play() {
        super.play();
        System.out.println("Applying reverb effect.");
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", with reverb";
    }
}
