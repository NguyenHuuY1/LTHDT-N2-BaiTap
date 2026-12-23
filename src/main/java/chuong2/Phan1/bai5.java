package chuong2.Phan1;

import java.util.Scanner;

public class bai5 {
    static class HCN {
        Scanner sc = new Scanner(System.in);
        int chieuDai,chieuRong;
        public HCN(){
            this.chieuDai=0;
            this.chieuRong=0;
        }
        public HCN(int dai,int rong){
            this.chieuDai=dai;
            this.chieuRong=rong;
        }
        void nhap_HCN(){
            System.out.print("Nhap chieu dai:");
            chieuDai=sc.nextInt();
            System.out.print("Nhap chieu rong:");
            chieuRong=sc.nextInt();
        }
        void xuat(){
            System.out.println("Chieu dai: "+chieuDai);
            System.out.println("Chieu rong: "+chieuRong);
            if (isSquare()==true) {
                System.out.println("Dien tich HCN: "+dientich());
            }else{
                System.out.println("Dien tich Hinh Vuong: "+dientich());
            }
            
        }
        int dientich(){
            return chieuDai*chieuRong;
        }
        boolean isSquare(){
            if(chieuDai==chieuRong){
                return false;
            }else{
                return true;
            }
        }
    }
    public static void main(String[] args) {
        HCN hcn = new HCN();
        hcn.nhap_HCN();
        hcn.isSquare();
        hcn.xuat();
    }
}
