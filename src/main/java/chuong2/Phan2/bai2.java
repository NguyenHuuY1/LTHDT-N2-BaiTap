package chuong2.Phan2;

import java.util.ArrayList;
import java.util.Scanner;

public class bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap khoang n can chay: ");
        int n= sc.nextInt();
        double tong=0;
        double TBC=1;
        ArrayList<Double> bai2 = new ArrayList<>();
        for(int i=0;i<n;i++){
            System.out.println("Phan tu thu "+(i+1)+" la: ");
            bai2.add(sc.nextDouble());
            tong=tong+bai2.get(i);
        }
        TBC=tong/n;
        System.out.println(bai2);
        System.out.println("Tong: "+tong);
        System.out.println("Trung bih cong: "+TBC);
    }
}
