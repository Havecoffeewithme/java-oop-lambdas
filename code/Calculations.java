



public class Calculations
{
    public static void main(String[] args)
    {


        Math add = (a,b) -> System.out.println(a + b );
        add.doMath(2,4);

        Math multiply = (a, b) -> System.out.println(a * b);
        multiply.doMath(100, 15);

        Math divide = (a,b ) -> System.out.println(a / b);
        divide.doMath(100, 2);

        Math powers = (a, b ) -> System.out.println(a ^ b);
        powers.doMath(50, 2);

        



    }
}
