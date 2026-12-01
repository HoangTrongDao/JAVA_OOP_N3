import java.util.*;

class GiangVien {
    private String ma;
    private String ten;
    private String boMon;

    public GiangVien(int stt, String ten, String boMon) {
        this.ma = String.format("GV%02d", stt);
        this.ten = ten.trim();
        this.boMon = vietTat(boMon);
    }
    private String vietTat(String s) {
        String[] words = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(Character.toUpperCase(w.charAt(0)));
        }
        return sb.toString();
    }

    public String getTen() {
        return ten;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + boMon;
    }
}

public class J05027 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<GiangVien> ds = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            String boMon = sc.nextLine();
            ds.add(new GiangVien(i, ten, boMon));
        }

        int q = Integer.parseInt(sc.nextLine().trim());
        while (q-- > 0) {
            String tuKhoa = sc.nextLine().trim();
            System.out.println("DANH SACH GIANG VIEN THEO TU KHOA " + tuKhoa + ":");
            
            String keyLower = tuKhoa.toLowerCase();
            for (GiangVien gv : ds) {
                if (gv.getTen().toLowerCase().contains(keyLower)) {
                    System.out.println(gv);
                }
            }
        }
        sc.close();
    }
}
