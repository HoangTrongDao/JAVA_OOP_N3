import java.util.*;

class TS {
    private String ma;
    private String ten;
    private float toan;
    private float ly;
    private float hoa;

    public String getMa() {
        return ma;
    }

    public float uutien() {
        String kv = ma.substring(0, 3);
        if (kv.equals("KV1")) {
            return 0.5f;
        } else if (kv.equals("KV2")) {
            return 1.0f;
        } else {
            return 2.5f;
        }
    }

    public float tongdiem() {
        return toan * 2 + ly + hoa + uutien();
    }

    private String formatDiem(float x) {
        if ((int) x == x) {
            return String.valueOf((int) x);
        }
        return String.format("%.1f", x);
    }

    // SỬA QUAN TRỌNG Ở ĐÂY: Dùng next() và nextFloat() để tự động bỏ qua mọi dòng trống/khoảng trắng
    public void nhap(Scanner sc) {
        ma = sc.next();
        sc.nextLine(); // Xóa ký tự xuống dòng thừa sau mã thí sinh
        
        ten = sc.nextLine().trim();
        while (ten.isEmpty()) { // Bỏ qua nếu có dòng trống trước họ tên
            ten = sc.nextLine().trim();
        }
        
        toan = sc.nextFloat();
        ly = sc.nextFloat();
        hoa = sc.nextFloat();
    }

    public String inThongTin(float diemChuan) {
        String trangThai = (tongdiem() >= diemChuan) ? "TRUNG TUYEN" : "TRUOT";
        return ma + " " + ten + " " + formatDiem(uutien()) + " " + formatDiem(tongdiem()) + " " + trangThai;
    }
}

public class J05057 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); // Sửa thành nextInt()
        ArrayList<TS> ds = new ArrayList<>();
        
        while (t-- > 0) {
            TS ts = new TS();
            ts.nhap(sc);
            ds.add(ts);
        }
        
        int chiTieu = sc.nextInt();
        
        ds.sort((a, b) -> {
            if (a.tongdiem() != b.tongdiem()) {
                return Float.compare(b.tongdiem(), a.tongdiem());
            }
            return a.getMa().compareTo(b.getMa());
        });
        
        int viTri = Math.min(chiTieu, ds.size()) - 1;
        float diemChuan = ds.get(viTri).tongdiem();

        System.out.printf("%.1f\n", diemChuan);
        for (TS x : ds) {
            System.out.println(x.inThongTin(diemChuan));
        }
        sc.close();
    }
}
