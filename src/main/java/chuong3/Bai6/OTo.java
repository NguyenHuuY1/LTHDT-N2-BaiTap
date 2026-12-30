package chuong3.Bai6;

public class OTo extends PhuongTien{
    private int soChoNgoi;
    public OTo(String hangSanXuat,int namSanXuat,double giaGoc,int soChoNgoi){
        super(hangSanXuat, namSanXuat, giaGoc);
        this.soChoNgoi=soChoNgoi;
    }
    @Override
    public double tinhThue(){
        if(soChoNgoi<7){
            return 15;
        }else{
            return 20;
        }
    }
    public void hienthi(){
        System.out.println("Hang san xuat: "+hangSanXuat);
        System.out.println("Nam san xuat: "+namSanXuat);
        System.out.println("Gia Goc: "+giaGoc+"trieu dong");
        System.out.println("So cho ngoi: "+soChoNgoi);
        System.out.println("Thue xe: "+tinhThue()+"%");
    }
}
