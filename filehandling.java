/*

File handling :





*/
import java.io.FileWriter;


class filehandling {
    public static void main(String[] args) throws Exception {
        FileWriter Wr = new FileWriter("demo.txt");
        Wr.write("Hi itz ezhil a Ui Ux designer");
        Wr.close();

        // FileReader re = new FileReader("demo.txt");
        // re.read("demo.txt");
        // System.out.println("Text added");


        // File fl = new File ("demo.txt");
        // System.out.println(fl.getName());
        // System.out.println(fl.exists());
        // System.out.println(fl.getAbsolutePath());
        // // // System.out.println(Wr.write("cbuf"));
        // // System.out.println(Wr);


    }
}