package chuong3.Bai6;

public class XeMay extends PhuongTien{
    private int dungTichXiLanh;
    public  XeMay(String hangSanXuat,int namSanXuat,int giaGoc,int dungTichXiLanh){
        super(hangSanXuat, namSanXuat, giaGoc);
        this.dungTichXiLanh=dungTichXiLanh;
    }
    @Override
    public double tinhThue(){
        if(dungTichXiLanh>175){
            return 15;
        }else{
            return 5;
        }
    }
        public void hienthi(){
        System.out.println("Hang san xuat: "+hangSanXuat);
        System.out.println("Nam san xuat: "+namSanXuat);
        System.out.println("Gia Goc: "+giaGoc + "trieu dong");
        System.out.println("Dung tich xi lanh: "+dungTichXiLanh +"cc");
        System.out.println("Thue xe: "+tinhThue()+"%");
    }
}
