import java.util.*;
public class sapxepvatinhtong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String s = sc.nextLine();
            StringBuilder ans = new StringBuilder();
            int tong = 0;

            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (Character.isDigit(c)) {
                    tong += c - '0';
                } else {
                    ans.append(c);
                }
            }
            char[] arr = ans.toString().toCharArray();
            Arrays.sort(arr);
            System.out.println(new String(arr) + tong);
        }
    }
}
