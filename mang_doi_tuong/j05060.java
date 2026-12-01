import java.util.*;

class PhuHo {
    private String ma;
    private String ten;
    private int tuoi;
    private int diemTB;
    private String xepLoai;

    public PhuHo(int stt, String ten, String ngaySinh, double lt, double th) {
        this.ma = String.format("PH%02d", stt);
        this.ten = ten.trim();
        
        int namSinh = Integer.parseInt(ngaySinh.trim().substring(6));
        this.tuoi = 2021 - namSinh;
        
        double thuong = 0;
        if (lt >= 8.0 && th >= 8.0) {
            thuong = 1.0;
        } else if (lt >= 7.5 && th >= 7.5) {
            thuong = 0.5;
        }
        
        int tb = (int) Math.round((lt + th) / 2.0 + thuong);
        this.diemTB = Math.min(tb, 10);
        
        // Xếp loại
        if (this.diemTB < 5) {
            this.xepLoai = "Truot";
        } else if (this.diemTB <= 6) {
            this.xepLoai = "Trung binh";
        } else if (this.diemTB == 7) {
            this.xepLoai = "Kha";
        } else if (this.diemTB == 8) {
            this.xepLoai = "Gioi";
        } else {
            this.xepLoai = "Xuat sac";
        }
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + tuoi + " " + diemTB + " " + xepLoai;
    }
}

public class j05060 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<PhuHo> ds = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            String ngaySinh = sc.nextLine();
            double lt = Double.parseDouble(sc.nextLine().trim());
            double th = Double.parseDouble(sc.nextLine().trim());
            ds.add(new PhuHo(i, ten, ngaySinh, lt, th));
        }

        for (PhuHo x : ds) {
            System.out.println(x);
        }
        sc.close();
    }
}
