package chuong2.Phan1;

import java.util.Scanner;

public class bai11 {
    static class SanPham {
        private String maSanPham;
        private String tenSanPham;
        private double donGia;
        private int soLuongTonKho;
        Scanner sc = new Scanner(System.in);
        public SanPham(){}
        public SanPham(String maSanPham,String tenSanPham,double donGia,int soLuongTonKho){
            this.maSanPham=maSanPham;
            this.tenSanPham=tenSanPham;
            this.donGia=donGia;
            this.soLuongTonKho=soLuongTonKho;
        }
        public String getMaSanPham() {
            return maSanPham;
        }
        public void setMaSanPham(String maSanPham) {
            this.maSanPham = maSanPham;
        }
        public String getTenSanPham() {
            return tenSanPham;
        }
        public void setTenSanPham(String tenSanPham) {
            this.tenSanPham = tenSanPham;
        }
        public double getDonGia() {
            return donGia;
        }
        public void setDonGia(double donGia) {
            if(donGia<=0){
                System.out.println("Gia phai lon hon 0.Vui long nhap lai don gia: ");
                this.donGia=sc.nextDouble();
            }else{
                this.donGia = donGia;
            }
            
        }
        public int getSoLuongTonKho() {
            if (soLuongTonKho<0) {
                System.out.println("So luong han ton kho khong duoc duoi 0.Vui long nhap lai: ");
                this.soLuongTonKho=sc.nextInt();
            }
            return soLuongTonKho;
        }
        public void setSoLuongTonKho(int soLuongTonKho) {
            this.soLuongTonKho = soLuongTonKho;
        }
        double tinhTongGiaTriTonKho(){
            return donGia*soLuongTonKho;
        }
        void banHang(int soLuongBan){
            if (soLuongTonKho-soLuongBan!=1) {
            }else{
                System.out.println("Het hang!");
            }
        }
        void nhap(){
            System.out.println("Nhap ma San pham: ");
            maSanPham=sc.nextLine();
            System.out.println("Nhap ten San Pham: ");
            tenSanPham=sc.nextLine();
            System.out.println("Nhap don gia: ");
            setDonGia(sc.nextDouble());
            System.out.println("Nhap so luong ton kho: ");
            setSoLuongTonKho(sc.nextInt());
        }
        void xuat(){
            System.out.println("_________________________________");
            System.out.println("Ma San Pham: "+getMaSanPham());
            System.out.println("Ten San Pham: "+getTenSanPham());
            System.out.println("Don gia: "+getDonGia());
            System.out.println("So luong ton kho: "+getSoLuongTonKho());
            System.out.println("Tong gia trij ton kho: "+tinhTongGiaTriTonKho());
        }
        public static void main(String[] args) {
            SanPham sp1 = new SanPham();
            sp1.nhap();
            sp1.xuat();
        }
        
    }
}
