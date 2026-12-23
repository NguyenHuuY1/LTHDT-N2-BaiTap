package chuong2.Phan2;

import java.util.ArrayList;
import java.util.Scanner;

public class bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap khoang n can chay: ");
        int n= sc.nextInt();
        ArrayList<Integer> bai1 = new ArrayList<>();
        for(int i=0;i<n;i++){
            System.out.println("Phan tu thu "+(i+1)+" la: ");
            bai1.add(sc.nextInt());
        }
        System.out.println(bai1);
    }
    
}
