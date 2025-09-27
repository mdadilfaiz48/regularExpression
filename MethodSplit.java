import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MethodSplit {
    public static void main(String[] args) {
//        Pattern p = Pattern.compile(" ");
//        String[] s = p.split("durga soft ware");// this split method present in pattern class.
//        for(String s1: s){
//            System.out.println(s1);
//        }
//    }

        String s = "durga soft ware";
        String[] s1 = s.split("\\s");
        for (String s2 : s1) {
             System.out.println(s2);
        }
    }
}
