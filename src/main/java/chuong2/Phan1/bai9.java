package chuong2.Phan1;

import java.util.Scanner;

public class bai9 {
    static class SanPham {
        private String tensp;
        private double donGia, giamGia;
        static Scanner sc = new Scanner(System.in);
        public SanPham(){

        }

        public SanPham(String tensp, double donGia, double giamGia) {
            this.tensp = tensp;
            this.donGia = donGia;
            this.giamGia = giamGia;
        }
        public SanPham(String tensp,double donGia){
            this(tensp,donGia,0);
        }
        
        private double getThueThuNhap(){
            return donGia*0.1;
        }
        
        

        public String getTensp() {
            return tensp;
        }

        public void setTensp(String tensp) {
            this.tensp = tensp;
        }

        public double getDonGia() {
            return donGia;
        }

        public void setDonGia(double donGia) {
            this.donGia = donGia;
        }

        public double getGiamGia() {
            return giamGia;
        }

        public void setGiamGia(double giamGia) {
            this.giamGia = giamGia;
        }

        void nhap() {
            System.out.println("_________________________________________________");
            System.out.print("Moi nhap ten san pham:");
            tensp=sc.nextLine();
            System.out.print("Moi nhap gia san pham:");
            donGia=sc.nextDouble();
            System.out.print("Nhap gia dang duoc giam:");
            giamGia=sc.nextDouble();
            sc.nextLine();
        }

        void xuat() {
            System.out.println("____________________________________________");
            System.out.println("Ten san pham:" + getTensp());
            System.out.println("Gia san pham:"+getDonGia());
            System.out.println("Giam gia san pham:"+getGiamGia());
            System.out.println("Thue san pham:" +getThueThuNhap());
        }
    }
    public static void main(String[] args) {
        SanPham sp1 = new SanPham();
        SanPham sp2 = new SanPham();
        sp1.nhap();
        sp2.setTensp("Banh Mi");
        sp2.setDonGia(10000);
        sp2.setGiamGia(0);
        System.out.println("_______________________________________");
        System.out.println("Thong tin san pham");
        sp1.xuat();
        sp2.xuat();
    }
}
