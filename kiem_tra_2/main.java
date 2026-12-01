// chuan hoa ten
public void Chuanhoa() {
        String[] d = date.split("/");

        if (d[0].length() == 1) d[0] = "0" + d[0];
        if (d[1].length() == 1) d[1] = "0" + d[1];

        date = d[0] + "/" + d[1] + "/" + d[2];

        String[] a = ten.trim().toLowerCase().split("\\s+");
        StringBuilder s = new StringBuilder();

        for (String x : a) {
            s.append(Character.toUpperCase(x.charAt(0)));
            s.append(x.substring(1)).append(" ");
        }

        ten = s.toString().trim();
    }

// thoi gian
public double doigio(){
            String[] p = thoidiem.trim().split(":");
            int gio = Integer.parseInt(p[0].trim());
            int phut = Integer.parseInt(p[1].trim());
            return gio + phut / 60.0;

        }
        public double thoigian(){
            return doigio() - 6.0;
        }
        public long thanhtich() {
            return Math.round(120.0 / thoigian());
        }
//doi hh::Ss
public static String doiGiaySangGioPhutGiay(int totalSeconds) {
    int hours = totalSeconds / 3600;
    int minutes = (totalSeconds % 3600) / 60;
    int seconds = totalSeconds % 60;
    return String.format("%02d:%02d:%02d", hours, minutes, seconds);
}
// chuan hoa ngay
public class DateNormalizer {
    public static String chuanHoaNgay(String s) {
        String[] parts = s.trim().split("/");
        int day = Integer.parseInt(parts[0].trim());
        int month = Integer.parseInt(parts[1].trim());
        int year = Integer.parseInt(parts[2].trim());
        return String.format("%02d/%02d/%04d", day, month, year);
    }


// lay nganh
public String getNganh(){
        String[] tu = this.bomon.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String s:tu){
            if (!s.isEmpty()){
                sb.append(Character.toUpperCase(s.charAt(0)));
            }
        }
        return sb.toString();
    }
// lay ki tu
char x = Character.toUpperCase(ma.charAt(0));
char y = Character.toUpperCase(ma.charAt(ma.length()-1));
// lop main
public class main{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<SV> ds = new ArrayList<>();
        for (int i=1;i<=n;i++){
            SV hs = new SV();
            hs.nhap(sc);
            ds.add(hs);
        }
        ds.sort((a,b)->{
            if(!a.getLop().equals(b.getLop())){
                return a.getLop().compareTo(b.getLop());
            }
            return a.getMa().compareTo(b.getMa());
        });
        for(SV sv : ds){
            System.out.println(sv);
        }
        sc.close();
    }
}