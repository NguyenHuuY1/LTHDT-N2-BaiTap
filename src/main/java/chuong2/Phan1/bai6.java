package chuong2.Phan1;

import java.util.Scanner;

public class bai6 {
    static class SanPham {
        Scanner sc =new Scanner(System.in);
        String ten;
        double giamgia, gia;

        public SanPham() {
            this.ten = "null";
            this.gia = 0;
            this.giamgia = 0;
        }

        public SanPham(String ten, double gia, double giamgia) {
            this.ten = ten;
            this.gia = gia;
            this.giamgia = giamgia;
        }

        void nhap() {
            System.out.println("Nhap Ten San Pham: ");
            ten=sc.nextLine();
            System.out.println("Nhap gia tien cua san pham: ");
            gia=sc.nextDouble();
            System.out.println("Nhap giam gia cua san pham");
            giamgia=sc.nextDouble();
        }

        double tinhThueNhapKhau() {
            return gia * 0.1;
        }

        void xuat() {
            System.out.println("Ten san pham: " + ten);
            System.out.println("Don gia: " + gia);
            System.out.println("Giam gia: " + giamgia);
            System.out.println("Thue nhap khau: " + tinhThueNhapKhau());
        }
    }

    public static void main(String[] args) {
        SanPham sp = new SanPham();
        sp.nhap();
        sp.xuat();
    }
}
