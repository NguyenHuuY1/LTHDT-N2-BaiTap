package chuong3.Bai5;

public class Main {
    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien("NNN", 18, "AB621", 8.7, "HCM");
        GiangVien gv1 = new GiangVien("BBB", 20, "HCM", "LTHDT", 15200000);
        sv1.hienthithongtin();
        gv1.hienthithongtin();
    }
}
