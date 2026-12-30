package chuong3.Bai3;

public class Main {

    public static void main(String[] args) {
        HinhTron tron1 = new HinhTron(10);
        HinhTamGiac tg1 = new HinhTamGiac(10, 8);
        System.out.println("Dien Tich Hinh Tron: "+tron1.DienTich());
        System.out.println("Dien Tich Hinh Tam Giac: "+tg1.DienTich());
    }
}
