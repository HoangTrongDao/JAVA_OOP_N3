import java.util.*;

class VDV2 implements Comparable<VDV2> {
    private static int stt = 1;
    private String ma;
    private String ten;
    private String date;
    private String sta;
    private String end;
    private int rank;

    public VDV2() {
        ma = "VDV" + String.format("%02d", stt++);
        ten = "";
        date = "";
        sta = "";
        end = "";
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public String chuanhoadate(String s) {
        String[] p = s.trim().split("/");
        int ngay = Integer.parseInt(p[0].trim());
        int thang = Integer.parseInt(p[1].trim());
        int nam = Integer.parseInt(p[2].trim());
        return String.format("%02d/%02d/%04d", ngay, thang, nam);
    }

    public int doitg(String s) {
        String[] p = s.trim().split(":");
        int h = Integer.parseInt(p[0]);
        int ph = Integer.parseInt(p[1]);
        int g = Integer.parseInt(p[2]);
        return h * 3600 + ph * 60 + g;
    }

    public String thg(int t) {
        if (t < 0) t = 0;
        int h = t / 3600;
        int ph = (t % 3600) / 60;
        int g = t % 60;
        return String.format("%02d:%02d:%02d", h, ph, g);
    }

    private int getUuTienSec() {
        String[] p = date.split("/");
        int namSinh = Integer.parseInt(p[2]);
        int tuoi = 2021 - namSinh; 
        if (tuoi < 18) return 0;
        if (tuoi < 25) return 1;
        if (tuoi < 32) return 2;
        return 3;
    }

    public int getThanhTichXepHangSec() {
        return (doitg(end) - doitg(sta)) - getUuTienSec();
    }

    public String thanhtich() {
        int sec = doitg(end) - doitg(sta);
        return thg(sec);
    }

    public String uutien() {
        return thg(getUuTienSec());
    }

    public String xephang() {
        return thg(getThanhTichXepHangSec());
    }

    public void nhap(Scanner sc) {
        ten = sc.nextLine().trim();
        date = chuanhoadate(sc.nextLine().trim());
        sta = sc.nextLine().trim();
        end = sc.nextLine().trim();
    }

    @Override
    public int compareTo(VDV2 o) {
        return Integer.compare(this.getThanhTichXepHangSec(), o.getThanhTichXepHangSec());
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + thanhtich() + " " + uutien() + " " + xephang() + " " + rank;
    }
}

public class J05056 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<VDV2> ds = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            VDV2 nv = new VDV2();
            nv.nhap(sc);
            ds.add(nv);
        }

        Collections.sort(ds);

        for (int i = 0; i < n; i++) {
            if (i == 0) {
                ds.get(i).setRank(1);
            } else {
                if (ds.get(i).getThanhTichXepHangSec() == ds.get(i - 1).getThanhTichXepHangSec()) {
                    ds.get(i).setRank(ds.get(i - 1).getRank());
                } else {
                    ds.get(i).setRank(i + 1);
                }
            }
        }

        for (VDV2 nv : ds) {
            System.out.println(nv);
        }
        sc.close();
    }
}
