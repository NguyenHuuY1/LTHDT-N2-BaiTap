package chuong2.Phan1;

import java.util.Scanner;

public class bai13 {
    static class NhanVien {
        private String maNhanVien;
        private String hoTen;
        private  double luongCoBan;
        private int soNgayCong;
        Scanner sc = new Scanner(System.in);
        public NhanVien(){}
        public NhanVien(String maNhanVien,String hoTen,double luongCoBan,int soNgayCong){
            this.maNhanVien=maNhanVien;
            this.hoTen=hoTen;
            this.luongCoBan=luongCoBan;
            this.soNgayCong=soNgayCong;
        }
        public String getMaNhanVien() {
            return maNhanVien;
        }
        public void setMaNhanVien(String maNhanVien) {
            this.maNhanVien = maNhanVien;
        }
        public String getHoTen() {
            return hoTen;
        }
        public void setHoTen(String hoTen) {
            this.hoTen = hoTen;
        }
        public double getLuongCoBan() {
            return luongCoBan;
        }
        public void setLuongCoBan(double luongCoBan) {
            if(luongCoBan<0){
                System.out.println("Luong co ban phai lon hon 0.Nhap lai: ");
                luongCoBan=sc.nextDouble();
            }else{
                this.luongCoBan = luongCoBan;
            }
            
        }
        public int getSoNgayCong() {
            return soNgayCong;
        }
        public void setSoNgayCong(int soNgayCong) {
            if(soNgayCong<0 || soNgayCong>31){
                System.out.println("Ngay khong hop le,nhap lai: ");
                soNgayCong=sc.nextInt();
            }else{
                this.soNgayCong = soNgayCong;
            }
        }
        double tinhLuongThucLinh(){
            return (luongCoBan*soNgayCong)/26;
        }
        void nhap(){
            System.out.println("Nhap ma nhan vien:");
            maNhanVien=sc.nextLine();
            System.out.println("Nhap ho ten: ");
            hoTen=sc.nextLine();
            System.out.println("Nhap luong co ban: ");
            setLuongCoBan(sc.nextDouble());
            sc.nextLine();
            System.out.println("Nhap so ngay cong: ");
            setSoNgayCong(sc.nextInt());
        }
        void hienthi(){
            System.out.println("Ma Nhan Vien: "+getMaNhanVien());
            System.out.println("Ho Ten: "+getHoTen());
            System.out.println("Luong co ban: "+getLuongCoBan());
            System.out.println("So ngay cong: "+getSoNgayCong());
            System.out.println("Tong thuc linh: "+tinhLuongThucLinh());
        }
        public static void main(String[] args) {
            NhanVien nv1= new NhanVien();
            nv1.nhap();
            nv1.hienthi();
        }
    }
}
