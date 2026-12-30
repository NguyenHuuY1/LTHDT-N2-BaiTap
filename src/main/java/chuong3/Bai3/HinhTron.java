package chuong3.Bai3;

public class HinhTron extends Hinh {
    private double bankinh;
    public HinhTron(){}
    public HinhTron(double bankinh){
        this.bankinh=bankinh;
    }
    @Override
    public double DienTich(){
        double dt = (bankinh*bankinh)*3.14;
        return dt;
    }
}
