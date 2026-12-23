package chuong2.Phan1;

import java.util.Scanner;

public class bai12 {
    static class hinhChuNhat {
        private double chieudai;
        private double chieurong;
        Scanner sc = new Scanner(System.in);

        public hinhChuNhat() {
            this.chieudai = 1.0;
            this.chieurong = 1.0;
        }

        public double getChieudai() {
            return chieudai;
        }

        public void setChieudai(double chieudai) {
            if (chieudai > 0) {
                this.chieudai = chieudai;
            }

        }

        public double getChieurong() {
            return chieurong;
        }

        public void setChieurong(double chieurong) {
            if (chieurong > 0) {
                this.chieurong = chieurong;
            }

        }
        double tinhChuVi(){
            return (chieudai+chieurong)*2;
        }
        double tinhDienTich(){
            return chieudai*chieurong;
        }
        boolean kiemTraHinhVuong(){
            if (chieudai==chieurong) {
                return false;
            }else{
                return true;
            }
        }
        void nhap(){
            System.out.println("Nhap chieu dai: ");
            setChieudai(sc.nextDouble());
            System.out.println("Nhap chieu rong: ");
            setChieurong(sc.nextDouble());
        }
        void xuat(){
            System.out.println("Chieu dai: "+getChieudai());
            System.out.println("Chieu Rong: "+getChieurong());
            System.out.println("Chu vi: "+tinhChuVi());
            System.out.println("Dien tich: "+tinhDienTich());
            if (kiemTraHinhVuong()==true) {
                System.out.println("Hinh chu nhat");
            }else{
                System.out.println("Hinh Vuong");
            }
        }
        public static void main(String[] args) {
            hinhChuNhat h1 = new hinhChuNhat();
            h1.nhap();
            h1.xuat();
        }

    }
}
