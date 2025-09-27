import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Chara {
    public static void main(String[] args) {
        Pattern p = Pattern.compile("[^a-zA-Z0-9]");
        Matcher m = p.matcher("a7b@z#9");
        while (m.find()){
            System.out.println(m.start()+"........"+m.group());
        }
    }
}
