import java.util.*;

class SinhVien {
    private String ten;
    private double tbc;
    private int rl;
    private String loaiHB;

    public SinhVien(String ten, double tbc, int rl) {
        this.ten = ten.trim();
        this.tbc = tbc;
        this.rl = rl;
        this.loaiHB = xetLoai();
    }

    private String xetLoai() {
        if (tbc >= 3.6 && rl >= 90) {
            return "XUATSAC";
        } else if (tbc >= 3.2 && rl >= 80) {
            return "GIOI";
        } else if (tbc >= 2.5 && rl >= 70) {
            return "KHA";
        } else {
            return "KHONG";
        }
    }

    public double getTbc() {
        return tbc;
    }

    public String getLoaiHB() {
        return loaiHB;
    }

    public void setLoaiHB(String loaiHB) {
        this.loaiHB = loaiHB;
    }

    @Override
    public String toString() {
        return ten + ": " + loaiHB;
    }
}

class XetHocBong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        ArrayList<SinhVien> dsGoc = new ArrayList<>();
        ArrayList<SinhVien> dsDuDieuKien = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            sc.nextLine(); 
            String ten = sc.nextLine();
            while (ten.trim().isEmpty()) { 
                ten = sc.nextLine();
            }
            double tbc = sc.nextDouble();
            int rl = sc.nextInt();

            SinhVien sv = new SinhVien(ten, tbc, rl);
            dsGoc.add(sv);
            if (!sv.getLoaiHB().equals("KHONG")) {
                dsDuDieuKien.add(sv);
            }
        }

        dsDuDieuKien.sort((a, b) -> Double.compare(b.getTbc(), a.getTbc()));


        if (dsDuDieuKien.size() > m && m > 0) {
            double diemChuan = dsDuDieuKien.get(m - 1).getTbc();
            for (SinhVien sv : dsDuDieuKien) {
                if (sv.getTbc() < diemChuan) {
                    sv.setLoaiHB("KHONG");
                }
            }
        } else if (m == 0) {
            for (SinhVien sv : dsDuDieuKien) {
                sv.setLoaiHB("KHONG");
            }
        }
        for (SinhVien sv : dsGoc) {
            System.out.println(sv);
        }
        sc.close();
    }
}
