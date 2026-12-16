package demo;

import java.util.Scanner;

public class demo {
    Scanner sc = new Scanner(System.in);
    private double Diem;
    private String hoTen;
    public demo(double diem, String hoTen) {
        Diem = diem;
        this.hoTen = hoTen;
    }
    public double getDiem() {
        return Diem;
    }
    public void setDiem(double diem) {
        if(diem < 0 || diem >10){
            System.out.println("Diem chi hop le tu 0 den 10,Moi nhap lai: ");
            diem=sc.nextDouble();
        }else{
            Diem = diem;
        }
    }
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public static void main(String[] args) {
        demo d1 = new demo(-1,"hahskdg");
        d1.setDiem(-1);
        System.out.println(d1.getDiem());
    }
}
