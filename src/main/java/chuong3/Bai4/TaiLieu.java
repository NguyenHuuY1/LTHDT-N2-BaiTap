package chuong3.Bai4;

import java.util.Scanner;

public class TaiLieu {
    String maTaiLieu;
    public TaiLieu(){}
    public TaiLieu(String maTaiLieu){
        this.maTaiLieu=maTaiLieu;
    }
    public void nhapThongTin(Scanner sc){
        System.out.print("Nhap ma Tai Lieu: ");
        this.maTaiLieu=sc.nextLine();
    }
    public void hienThiThongTin(){
        System.out.println("Ma Tai Lieu: "+maTaiLieu);
    }
}
