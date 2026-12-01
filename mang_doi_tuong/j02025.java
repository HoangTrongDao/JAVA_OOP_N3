import java.util.*;

public class j02025 {
    static int n;
    static Integer[] a;
    static ArrayList<ArrayList<Integer>> res;
    static ArrayList<Integer> cur;

    static boolean isPrime(int x) {
        if (x < 2) return false;
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) return false;
        }
        return true;
    }

    static void backtrack(int idx, int sum) {
        if (isPrime(sum)) {
            res.add(new ArrayList<>(cur));
        }
        for (int i = idx; i < n; i++) {
            cur.add(a[i]);
            backtrack(i + 1, sum + a[i]);
            cur.remove(cur.size() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        while (t-- > 0) {
            n = sc.nextInt();
            a = new Integer[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            Arrays.sort(a, Collections.reverseOrder());
            res = new ArrayList<>();
            cur = new ArrayList<>();
            backtrack(0, 0);
            res.sort((x, y) -> {
                int len = Math.min(x.size(), y.size());
                for (int i = 0; i < len; i++) {
                    if (!x.get(i).equals(y.get(i))) {
                        return Integer.compare(x.get(i), y.get(i));
                    }
                }
                return Integer.compare(x.size(), y.size());
            });
            for (ArrayList<Integer> list : res) {
                for (int i = 0; i < list.size(); i++) {
                    System.out.print(list.get(i) + (i == list.size() - 1 ? "" : " "));
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
