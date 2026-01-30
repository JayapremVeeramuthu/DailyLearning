import java.util.*;
import java.util.regex.Pattern;

class regex {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter input : ");
        String input = sc.nextLine();

        boolean result = Pattern.matches("\\d+",input);

        if(result)
        {
            System.out.println("Contains digits");
        }
        else {
            System.out.println("Contains other characters");
        }




    }

}