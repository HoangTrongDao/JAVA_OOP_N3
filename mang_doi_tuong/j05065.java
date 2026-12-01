import java.util.*;

class NhanVien {
    private String ten;
    private String chucVu;
    private String bacLuongStr;
    private String soHieuStr;
    private int bacLuong;
    private int soHieu;

    public NhanVien(String chucVu, String bacLuongStr, String soHieuStr, String ten) {
        this.chucVu = chucVu;
        this.bacLuongStr = bacLuongStr;
        this.soHieuStr = soHieuStr;
        this.bacLuong = Integer.parseInt(bacLuongStr);
        this.soHieu = Integer.parseInt(soHieuStr);
        this.ten = ten.trim();
    }

    public String getChucVu() {
        return chucVu;
    }

    public int getBacLuong() {
        return bacLuong;
    }

    public int getSoHieu() {
        return soHieu;
    }

    @Override
    public String toString() {
        return ten + " " + chucVu + " " + soHieuStr + " " + bacLuongStr;
    }
}

public class j05065 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<NhanVien> ds = new ArrayList<>();

        int cntGD = 0, cntTP = 0, cntPP = 0;

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            while (line.isEmpty()) { 
                line = sc.nextLine().trim();
            }

           
            int spaceIdx = line.indexOf(' ');
            String ma = line.substring(0, spaceIdx);
            String ten = line.substring(spaceIdx + 1).trim();

            String cv = ma.substring(0, 2);
            String bacLuong = ma.substring(2, 4);
            String soHieu = ma.substring(4);

            // Kiểm tra giới hạn số lượng chức vụ
            if (cv.equals("GD")) {
                if (cntGD < 1) {
                    cntGD++;
                } else {
                    cv = "NV";
                }
            } else if (cv.equals("TP")) {
                if (cntTP < 3) {
                    cntTP++;
                } else {
                    cv = "NV";
                }
            } else if (cv.equals("PP")) {
                if (cntPP < 3) {
                    cntPP++;
                } else {
                    cv = "NV";
                }
            }

            ds.add(new NhanVien(cv, bacLuong, soHieu, ten));
        }

        // Sắp xếp bậc lương giảm dần, số hiệu tăng dần
        ds.sort((a, b) -> {
            if (a.getBacLuong() != b.getBacLuong()) {
                return Integer.compare(b.getBacLuong(), a.getBacLuong());
            }
            return Integer.compare(a.getSoHieu(), b.getSoHieu());
        });

        int m = Integer.parseInt(sc.nextLine().trim());
        while (m-- > 0) {
            String query = sc.nextLine().trim();
            for (NhanVien nv : ds) {
                if (nv.getChucVu().equals(query)) {
                    System.out.println(nv);
                }
            }
            System.out.println(); // Dòng trống sau mỗi nhóm truy vấn
        }
        sc.close();
    }
}
