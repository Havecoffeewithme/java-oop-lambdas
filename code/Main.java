

public class Main
{

    public static void main(String[] args)
    {


        Nameable repeatNames = (first, last, num ) ->
        {
            String s = "";
            for(int i = 0 ; i < num; i++)
            {
                s += first;
                s += last;


            }
            return s;

        };
        System.out.println(repeatNames.getOneSting("James", "Dee", 4));


        // String gets first n chars
        Nameable getSubstring = (string1, string2, numLetters) -> { String s=""; s += string1.substring(0, numLetters); s += string2.substring(0, numLetters); return s; };
        System.out.println(getSubstring.getOneSting("monna", "xuma", 3));

        Nameable capString = (s1, s2, num) -> { String s=""; s+= s1.substring(0,num).toUpperCase(); s+= " & "; s+= s2.substring(0,num).toUpperCase(); return s; };
        System.out.println(capString.getOneSting("encore", "jayz",3));
        System.out.println(capString.getOneSting("treysongz", "taken",5));
        System.out.println(capString.getOneSting("nickiminaj", "drake",5));


        // get letters at position n
        Nameable nthChars = (str1, str2, n ) -> {return "" + str1.charAt(n) + str2.charAt(n);};
        System.out.println(nthChars.getOneSting("monna", "zoro",2 ));




    }
}
