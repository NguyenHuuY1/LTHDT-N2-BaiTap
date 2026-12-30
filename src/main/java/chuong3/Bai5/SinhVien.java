package chuong3.Bai5;

public class SinhVien extends Nguoi{
    private String maSV;
    private double DTB;

    public SinhVien(String hoTen,int tuoi,String maSV,double DTB,String diaChi){
        super(hoTen, tuoi, diaChi);
        this.maSV=maSV;
        this.DTB=DTB;
    }
    @Override
    public void hienthithongtin(){
        System.out.println("Ho ten: "+hoTen);
        System.out.println("Tuoi: "+tuoi);
        System.out.println("Dia chi: "+diaChi);
        System.out.println("Ma Sinh Vien: "+maSV);
        System.out.println("Diem Trung Binh: "+DTB);
    }
}
