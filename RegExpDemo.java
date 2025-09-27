import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegExpDemo {

    public static void main(String[] args) {
        int count = 0;
        Pattern p = Pattern.compile("cd");
        Matcher m = p.matcher("ababbaab");

        while(m.find())
        {
            count++;
            System.out.println(m.start()+"......."+m.end()+"........"+m.group());
        }
        System.out.println("the total no of occurrences:"+count);
    }


}
