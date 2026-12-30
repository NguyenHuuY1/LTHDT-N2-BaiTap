package chuong3.Bai5;

public class GiangVien extends Nguoi{
    private String monGiangDay;
    private double mucLuong;
    public GiangVien(String hoTen,int tuoi,String diaChi,String monGiangDay,double mucLuong){
        super(hoTen, tuoi, diaChi);
        this.monGiangDay=monGiangDay;
        this.mucLuong=mucLuong;
    }
    @Override
    public void hienthithongtin(){
        System.out.println("Ho ten: "+hoTen);
        System.out.println("Tuoi: "+tuoi);
        System.out.println("Dia chi: "+diaChi);
        System.out.println("Mon Giang Day: "+monGiangDay);
        System.out.println("Muc Luong: "+mucLuong);
    }
}
