import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
class files {

    public static void main(String[] args)throws Exception {
        
        File fl = new File("sdfasdfasdf.java");
        System.out.println(fl.getAbsolutePath());

        FileWriter wr = new FileWriter("exe.java");

        wr.write("hey hello vanakam");

        wr.close();

        FileReader re = new FileReader("demo.txt");
    
        int ch;

        while((ch = re.read()) !=-1)
        {
            System.out.print((char) ch);

        }
        re.close();




    }
}