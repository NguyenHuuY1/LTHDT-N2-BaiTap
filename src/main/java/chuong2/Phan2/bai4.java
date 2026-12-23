package chuong2.Phan2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap khoang n can chay: ");
        int n= sc.nextInt();
        ArrayList<Integer> bai4 = new ArrayList<>();
        for(int i=0;i<n;i++){
            System.out.println("Phan tu thu "+(i+1)+" la: ");
            bai4.add(sc.nextInt());
        }
        System.out.println(bai4);
        Collections.sort(bai4,Collections.reverseOrder());
        System.out.println("Sap xep giam dan: "+bai4);
    }
}
