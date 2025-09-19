

public class Cat extends Animal implements Speakable
{

    private final boolean sprayedNeutered;

    public Cat(final int yearBorn, final int weight, final boolean sprayedNeutered)
    {
        super(yearBorn, weight);
        this.sprayedNeutered = sprayedNeutered;
    }




    @Override
    public void speak() {
        System.out.println("meooowwwwwwwww");
    }


    @Override
    public void whisper()
    {
        System.out.println("meeeeeeeeeeeee");

    }
}
