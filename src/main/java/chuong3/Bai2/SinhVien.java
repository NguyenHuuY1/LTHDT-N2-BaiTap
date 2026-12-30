package chuong3.Bai2;

public class SinhVien extends Nguoi {
    private String nganhHoc;
    public SinhVien(){}
    public SinhVien(String ten,int tuoi,String nganhHoc){
        this.ten=ten;
        this.tuoi=tuoi;
        this.nganhHoc=nganhHoc;
    }
    public void hienThiThongTin(){
        System.out.println("Ten: "+ten);
        System.out.println("Tuoi: "+tuoi);
        System.out.println("Nganh hoc: "+nganhHoc);
    }
}
