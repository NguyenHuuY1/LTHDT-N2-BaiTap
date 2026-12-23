package chuong2.Phan1;

import java.util.Scanner;

public class bai7 {
    static class SanPham {
        private String tensp;
        static Scanner sc = new Scanner(System.in);
        public SanPham(){

        }

        public SanPham(String tensp, double giaSP, double giamGia) {
            this.tensp = tensp;
        }

        void nhap() {
            System.out.println("_________________________________________________");
            System.out.print("Moi nhap ten san pham:");
            tensp=sc.nextLine();
        }

        void xuat() {
            System.out.println("____________________________________________");
            System.out.println("Ten san pham:" + tensp);
        }
    }
    public static void main(String[] args) {
        SanPham sp1 = new SanPham();
        SanPham sp2 = new SanPham();
        sp1.nhap();
        sp2.nhap();
        System.out.println("_______________________________________");
        System.out.println("Thong tin san pham");
        sp1.xuat();
        sp2.xuat();
    }
}
