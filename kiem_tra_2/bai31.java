import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
class H implements Comparable<H> {
    private String maD;
    private String ten;
    private String sdt;
    private String ngaymuaS;
    private LocalDate ngaymua;
    private List<Hang> dshang;
    private long tongtien;
    public H(int stt, String ten, String sdt, String ngaymuaS, List<Hang> dshang) {
        this.ten = ten.trim();
        this.maD = taomadon(this.ten, stt);
        this.sdt = sdt.trim();
        this.ngaymuaS = ngaymuaS.trim();

        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        this.ngaymua = LocalDate.parse(this.ngaymuaS, f);
        this.dshang = dshang;
        this.tongtien = tinhTong();
    }

    private String taomadon(String ten, int stt) {
        String[] tu = ten.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String s : tu) {
            if (!s.isEmpty()) {
                sb.append(Character.toUpperCase(s.charAt(0)));
            }
        }
        sb.append(String.format("%03d", stt));
        return sb.toString();
    }

    private long tinhTong() {
        double sum = 0;
        for (Hang h : dshang) {
            sum += h.tong();
        }
        return Math.round(sum);
    }

    @Override
    public int compareTo(H other) {
        return other.ngaymua.compareTo(this.ngaymua);
    }

    @Override
    public String toString() {
        return maD + " " + ten + " " + ngaymuaS + " " + tongtien;
    }
}

class Hang {
    private String maH;
    private String tenH;
    private int sl;
    private double gia;
    public Hang(int stt, String tenH, int sl, double gia) {
        this.maH = String.format("MH%03d", stt);
        this.tenH = tenH;
        this.sl = sl;
        this.gia = gia;
    }
    public double tong() {
        return this.gia * this.sl;
    }
}
public class bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = Integer.parseInt(sc.nextLine().trim());
        ArrayList<H> ds = new ArrayList<>();
        int stt = 1;
        for (int i = 1; i <= m; i++) {
            String ten = sc.nextLine().trim();
            String sdt = sc.nextLine().trim();
            String ngaymua = sc.nextLine().trim();

            int n = Integer.parseInt(sc.nextLine().trim());
            ArrayList<Hang> ds1 = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                String tenH = sc.nextLine().trim();
                int sl = Integer.parseInt(sc.nextLine().trim());
                double gia = Double.parseDouble(sc.nextLine().trim());
                ds1.add(new Hang(stt++, tenH, sl, gia));
            }
            ds.add(new H(i, ten, sdt, ngaymua, ds1));
        }
        Collections.sort(ds);
        for (H dh : ds) {
            System.out.println(dh);
        }
        sc.close();
    }
}
