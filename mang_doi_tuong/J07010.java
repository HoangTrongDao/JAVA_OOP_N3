import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

class SinhVien {
    private String ma;
    private String ten;
    private String lop;
    private String ngaySinh;
    private float gpa;

    public SinhVien(int stt, String ten, String lop, String ngaySinh, float gpa) {
        this.ma = String.format("B20DCCN%03d", stt);
        this.ten = ten.trim();
        this.lop = lop.trim();
        this.ngaySinh = chuanHoaNgay(ngaySinh.trim());
        this.gpa = gpa;
    }

    private String chuanHoaNgay(String s) {
        String[] parts = s.split("/");
        String ngay = parts[0].length() == 1 ? "0" + parts[0] : parts[0];
        String thang = parts[1].length() == 1 ? "0" + parts[1] : parts[1];
        String nam = parts[2];
        return ngay + "/" + thang + "/" + nam;
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + ngaySinh + " " + String.format("%.2f", gpa);
    }
}

public class J07010 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SV.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<SinhVien> ds = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            String lop = sc.nextLine();
            String ngaySinh = sc.nextLine();
            float gpa = Float.parseFloat(sc.nextLine().trim());
            ds.add(new SinhVien(i, ten, lop, ngaySinh, gpa));
        }

        for (SinhVien sv : ds) {
            System.out.println(sv);
        }
        sc.close();
    }
}
