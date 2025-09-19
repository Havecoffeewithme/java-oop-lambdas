import java.util.ArrayList;
import  java.util.List;

public class Veterinarian
{
    private final List<Animal> animals;

    Veterinarian()
    {
        animals = new ArrayList<>();

        animals.add(new Cat(2020, 20, true));
        animals.add(new Cat(2021, 23, true));
        animals.add(new Cat(2022, 24, false));
        animals.add(new Cat(2023, 25, true));
        animals.add(new Cat(2024, 27, false));




    }

}
