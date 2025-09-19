

public interface Speakable
{
    public final int MAX_DB = 194;

    public abstract void speak();

    void whisper(); // still public and abstract

    default int getSilenceLevel()
    {
        return 0;
    }


}
