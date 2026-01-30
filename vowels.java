
import java.util.Scanner;
import java.util.regex.Pattern;


class vowels {

    public static void main(String[] args) {
        
        Scanner sc  = new Scanner(System.in);

        String fn = sc.nextLine();
        
        // String regex = "\\+91+\\ +.{10,}";
        String regex = ".*[aeiouAEIOU].*";

       if(Pattern.matches(regex,fn))
       {
        System.out.println("Its vowel");
       }
       else
       {
        System.out.println("its not a vowel ");
       }
        


    }

} 