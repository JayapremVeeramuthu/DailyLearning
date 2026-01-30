
import java.util.Scanner;
import java.util.regex.Pattern;


class regexemail {

    public static void main(String[] args) {
        
        Scanner sc  = new Scanner(System.in);

        String fn = sc.nextLine();
        
        // String regex = "\\+91+\\ +.{10,}";
        String regex = "[A-Z]{5}+[0-9]{4}+[A-Z]{1}";

       if(Pattern.matches(regex,fn))
       {
        System.out.println("Its a valid pancard");
       }
       else
       {
        System.out.println("its not a valid card ");
       }
        


    }

}