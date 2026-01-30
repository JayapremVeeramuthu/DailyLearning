
import java.io.BufferedReader;
import java.io.FileReader;



class buffer {

    public static void main(String[] args)throws Exception {
        
        BufferedReader br = new BufferedReader( new FileReader ("demo.txt"));
        BufferedReader br1 = new BufferedReader( new FileReader ("demo1.txt"));

        String line;
        String line1;

        while((line = br.readLine()) != null && (line1 = br1.readLine()) != null)
        {
            System.out.println(line); 
            System.out.println(line1); 
        }
        // br.close();

    }
}