
import java.util.*;
import java.util.regex.Pattern;


class pass {

    public static void main(String[] args) {
        
        Scanner sc  = new Scanner (System.in);

        String password = sc.nextLine();

       String prem = "(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%&]).{8,}";


        if(Pattern.matches(prem, password))
        {
            System.out.println("Valid password");
        }
        else 
        {
            System.out.println("Invalid password");
        }

        
        




        
    }


}