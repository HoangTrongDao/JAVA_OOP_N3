import java.util.*;

public class dailong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String max_chuoi = "";
        while (sc.hasNext()) {
            String line = sc.next();
            if (line.length() > max_chuoi.length()) {
                max_chuoi = line;
            }
        }
        System.out.println(max_chuoi + " - " + max_chuoi.length());
    }
}
