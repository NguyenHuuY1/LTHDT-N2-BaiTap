package chuong2.Phan1;

import java.util.Scanner;

public class bai2 {
    static class Employee {
        Scanner sc = new Scanner(System.in);
        long CCCD;
        String hoTen;
        public Employee(){
            this.hoTen="null";
            this.CCCD=0;
        }

        public Employee(int CCCD,String hoTen) {
            this.CCCD = CCCD;
            this.hoTen = hoTen;
        }

         void nhap() {
            System.out.println("Nhap Ho Ten:");
            hoTen = sc.nextLine();
            System.out.println("Nhap CCCD:");
            CCCD = sc.nextLong();
        }

         void xuat() {
            System.out.println("Ho Ten:" + hoTen);
            System.out.println("So CCCD:"+CCCD);
        }

    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.nhap();
        e.xuat();
    }
}
