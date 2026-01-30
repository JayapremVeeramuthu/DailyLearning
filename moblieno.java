
import java.util.Scanner;
import java.util.regex.Pattern;


class regexemail {

    public static void main(String[] args) {
        
        Scanner sc  = new Scanner(System.in);

        String fn = sc.nextLine();
        
        // String regex = "\\+91+\\ +.{10,}";
        String regex = "\\+91 [0-9]{10}";

       if(Pattern.matches(regex,fn))
       {
        System.out.println("Its a valid number");
       }
       else
       {
        System.out.println("Invalid");
       }
        


    }

}