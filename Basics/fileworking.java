package dsa;
import java.io.*;
public class fileworking {
    public static void main(String[] args) {
        //create
        try{
            File fo=new File("src/dsa/note.txt");
            fo.createNewFile();
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
        //write
        try{
            FileWriter fw=new FileWriter("src/dsa/note.txt");
            fw.write("HI");
            fw.close();
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
        // read
        try (BufferedReader br = new BufferedReader(new FileReader("src/dsa/note.txt"))) {while (br.ready()) {
                System.out.println(br.readLine());
            }
      }catch(IOException e)
       {
        System.out.println(e.getMessage());
    }
        // create and delete
        try{
            File fo=new File("src/dsa/random.txt");
            fo.createNewFile();
            if(fo.delete()){
                System.out.println(fo.getName());
            }
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
