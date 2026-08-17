package uz.pdp.task5;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {

        String phone1 = "+998901234567";
        String phone2 = "998901234567";
        String phone3 = "+99890123456";
        String phone4 = "+9989012345678";
        String phone5 = "+998880042605";

        Pattern pattern = Pattern.compile("^\\+998 \\d{9}$");
        Matcher matcher = pattern.matcher(phone1);
        System.out.println(matcher.matches());

        Matcher matcher1 = pattern.matcher(phone1);
        System.out.println(matcher1.matches());

        Matcher matcher2 = pattern.matcher(phone1);
        System.out.println(matcher2.matches());

        Matcher matcher3 = pattern.matcher(phone1);
        System.out.println(matcher3.matches());

        Matcher matcher4 = pattern.matcher(phone1);
        System.out.println(matcher4.matches());


        String s = "Uyda 3ta mushuk va 12ta baliq bor";
        Pattern pattern2 = Pattern.compile("\\d+");
        Matcher matcher5 = pattern2.matcher(s);
        while (matcher5.find()){
            System.out.println(matcher5.group());
        }

    }
}
