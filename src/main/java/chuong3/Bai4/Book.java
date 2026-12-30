package chuong3.Bai4;

import java.util.Scanner;

public class Book extends TaiLieu{
    private String tenSach;
    private int tongSoSach;
    private int soSachDangMuon;
    public Book(){}
    public Book(String tenSach,int tongSosach,int soSachDangMuon){
        this.tenSach=tenSach;
        this.tongSoSach=tongSosach;
        this.soSachDangMuon=soSachDangMuon;
    }
    public Book(String maTaiLieu,String tenSach,int tongSoSach,int soSachDangMuon){
        super(maTaiLieu);
        this.tenSach=tenSach;
        this.tongSoSach=tongSoSach;
        this.soSachDangMuon=soSachDangMuon;
    }
    @Override
    public void nhapThongTin(Scanner sc){
        System.out.print("Nhap ma tai lieu: ");
        maTaiLieu=sc.nextLine();
        System.out.print("Nhap ten sach:");
        tenSach=sc.nextLine();
         System.out.print("Nhap tong so sach:");
        tongSoSach=sc.nextInt();
         System.out.print("Nhap so sach dang muon:");
        soSachDangMuon=sc.nextInt();
    }
    public void inTenSach(){
        System.out.println("Ten sach: "+tenSach+"("+maTaiLieu+")");
    }
    public int tinhSoSachConLai(){
        return tongSoSach-soSachDangMuon;
    }
}
