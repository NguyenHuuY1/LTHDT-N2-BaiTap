package chuong2.Phan1;

import java.util.Scanner;

public class bai8 {
    static class SanPham {
        private String tensp;
        double donGia, giamGia;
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
            System.out.println("Ten san pham:" + tensp);
            System.out.println("Gia san pham:"+donGia);
            System.out.println("Giam gia san pham:"+giamGia);
            System.out.println("Thue san pham:" +getThueThuNhap());
        }
    }
    public static void main(String[] args) {
        SanPham sp1 = new SanPham();
        SanPham sp2 = new SanPham("Cafe",10000);
        sp1.nhap();
        System.out.println("_______________________________________");
        System.out.println("Thong tin san pham");
        sp1.xuat();
        sp2.xuat();
    }
}
