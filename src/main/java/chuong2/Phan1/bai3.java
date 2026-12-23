package chuong2.Phan1;

import java.util.Scanner;

public class bai3 {
    static class tinhTong {
        int x, y, tong;

        public tinhTong(int x, int y) {
            tong = x + y;
        }

        void xuat() {
            System.out.println("Tong cua x va y: " + tong);
        }
    }

    public class Main {
        public static void main(String[] args) {
            int x, y;
            Scanner sc = new Scanner(System.in);
            System.out.print("Moi ban nhap gia tri cua x: ");
            x = sc.nextInt();
            System.out.print("Moi nhap gia tri cua y: ");
            y = sc.nextInt();
            tinhTong tong = new tinhTong(x, y);
            tong.xuat();
            sc.close();
        }
    }

}