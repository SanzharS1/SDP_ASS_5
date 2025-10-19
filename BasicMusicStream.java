public class BasicMusicStream implements MusicStream {
    @Override
    public void play() {
        System.out.println("Playing music...");
    }

    @Override
    public void stop() {
        System.out.println("Stopping music...");
    }

    @Override
    public String getDescription() {
        return "Basic music stream";
    }
}
