package uz.pdp.task2;

import uz.pdp.task4.Product;

import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("files/products.txt"))){
            bw.write(String.valueOf(new Products("Apple",10,20)));
            bw.write(String.valueOf(new Products("Apple",10,20)));
            bw.write(String.valueOf(new Products("Apple",10,20)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try(BufferedReader br = new BufferedReader(new FileReader("files/products.txt"))){
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
