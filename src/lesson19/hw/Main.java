package lesson19.hw;

import java.io.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {

        try (FileInputStream fis = new FileInputStream("text2.txt")) {
            int i;
            while ((i = fis.read())!= -1) {
                System.out.println((char)i);
            }
        }
//        FileWriter fw = new FileWriter("text2.txt");
//        fw.append("Привеееет мир");
//        fw.flush();
//        fw.close();

//        try {
//            FileOutputStream out = new FileOutputStream("test.txt");
//            String str = "Hello World!";
//
//            byte[] buff = str.getBytes();
//            System.out.println(Arrays.toString(buff));
//            System.out.println((char)27);
//            out.write(buff);
//            out.close();
//        } catch (FileNotFoundException e) {
//            System.out.println("File not found");
//        } catch (IOException e) {
//            System.out.println("Файл не доступен");
//        }

    }
}
