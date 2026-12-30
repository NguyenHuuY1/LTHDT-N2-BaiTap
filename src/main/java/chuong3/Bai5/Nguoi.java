package chuong3.Bai5;

public class Nguoi {
    String hoTen;
    int tuoi;
    String diaChi;
    public Nguoi(String hoTen,int tuoi,String diaChi){
        this.hoTen=hoTen;
        this.tuoi=tuoi;
        this.diaChi=diaChi;
    }
    public void hienthithongtin(){
        System.out.println("Ho ten: "+hoTen);
        System.out.println("Tuoi: "+tuoi);
        System.out.println("Dia chi: "+diaChi);
    }
}
