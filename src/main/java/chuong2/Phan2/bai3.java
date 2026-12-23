package chuong2.Phan2;

import java.util.ArrayList;
import java.util.Scanner;

public class bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so luong sinh vien can them: ");
        int n=sc.nextInt();
        sc.nextLine();
        ArrayList<String> bai3 = new ArrayList<>();
        for(int i=0;i<n;i++){
            System.out.println("Nhap sinh vien can them thu "+(i+1)+": ");
            bai3.add(sc.nextLine());

        }
        System.out.println(bai3);
        System.out.println("Tong sinh vien: "+bai3.size());
    }
}
