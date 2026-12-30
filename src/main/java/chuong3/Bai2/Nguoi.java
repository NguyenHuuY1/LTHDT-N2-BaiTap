package chuong3.Bai2;

public class Nguoi {
    String ten;
    int tuoi;
    public Nguoi(){}
    public Nguoi(String ten,int tuoi){
        this.ten=ten;
        this.tuoi=tuoi;
    }
    public void hienThiThongTin(){
        System.out.println("Ho ten: "+ten);
        System.out.println("Tuoi: "+tuoi);
    }
}
