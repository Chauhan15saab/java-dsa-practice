package dsa;
import java.io.*;
public class FileHandling {
    public static void main(String[] args) {
//        try(InputStreamReader isr=new InputStreamReader(System.in)) {
//            System.out.print("Enter some letters:");
//            int letters = isr.read();
//            while (isr.ready()) {
//                System.out.println((char) letters);
//                letters = isr.read();
//            }
//            System.out.println();
//        }
//        catch (IOException e){
//            System.out.println(e.getMessage());
//        }
//        try (FileReader fr = new FileReader("src/dsa/p.txt")) {
//            int letters = fr.read();
//            while (fr.ready()) {
//                System.out.println((char) letters);
//                letters = fr.read();
//            }
//            System.out.println();
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }
//
//
//        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
//            System.out.println("You typed: " + br.readLine());
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }
//
//
//        try (BufferedReader br = new BufferedReader(new FileReader("src/dsa/p.txt"))) {
//            while (br.ready()) {
//                System.out.println(br.readLine());
//            }
//      }catch(
//    IOException e)
//
//    {
//        System.out.println(e.getMessage());
//    }

        try(OutputStreamWriter osw=new OutputStreamWriter(System.out)){
            osw.write("hello");
            osw.write(97);
            osw.write('\n');
            char [] arr="hell".toCharArray();
            osw.write(arr);
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }


        try(FileWriter fw=new FileWriter("src/dsa/p.txt",true)){
            fw.write("HOW ARE YOU?");
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }

        try(BufferedWriter bw=new BufferedWriter(new FileWriter("src/dsa/p.txt",true))){
            bw.write("HOW ARE YOU?");
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
}
}
