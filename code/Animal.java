

abstract public class Animal
{
    private final int yearBorn;
    private final int weight;

    /**
     *
     * @param yearBorn : year the animal was born.
     * @param weight  : the weight of the animal.
     */
    Animal(final int yearBorn, final int weight)
    {
        this.yearBorn = yearBorn;
        this.weight   = weight;

    }

    public int getYearBorn()
    {
        return yearBorn;
    }

    public int getWeight()
    {
        return weight;
    }




}
