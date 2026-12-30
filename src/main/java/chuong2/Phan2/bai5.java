package chuong2.Phan2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai5 {
    Scanner sc = new Scanner(System.in);
    ArrayList<String> ds = new ArrayList<>();

    void nhap() {
        System.out.println("__________________________");
        System.out.println("Nhap danh sach ho ten");
        System.out.print("Nhap so luong danh sach:");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten:");
            ds.add(sc.nextLine());
        }
    }

    void xuat() {
        System.out.println("____________________________________");
        System.out.println("Xuat danh sach");
        System.out.println(ds);
    }

    void sapxep() {
        System.out.println("_____________________________");
        System.out.println("Sap xep danh sach");
        Collections.sort(ds,Collections.reverseOrder());
        System.out.println(ds);
    }

    void ngaunhien() {
        System.out.println("_____________________________________");
        System.out.println("Xuat danh sach sap xep ngau nhien");
        Collections.shuffle(ds);
        System.out.println(ds);
    }

    void xoa() {
        System.out.println("____________________________________");
        System.out.print("Nhap ho ten can xoa:");
        String delete = sc.nextLine();
        boolean check = true;
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).equalsIgnoreCase(delete)) {
                ds.remove(i);
                check = true;
            }
        }
        if (!check) {
            System.out.println("Khong tim thay ten trong danh sach");
        } else {
            System.out.println("Da tim thay ten trong danh sach");
            System.out.println(ds);
        }
    }

    void menu() {
        int chon;
        do {
            System.out.println("---------Menu-----------");
            System.out.println("1.Nhap danh sach");
            System.out.println("2.Xuat danh sach");
            System.out.println("3.Sap xep danh sach giam dan");
            System.out.println("4.Sap xep danh sach ngau nhien");
            System.out.println("5.Xoa ten trong danh sach");
            System.out.println("6. Thoat");
            System.out.println("-------------------------");
            System.out.print("Nhap lua chon: ");
            chon = sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    nhap();
                    break;
                case 2:
                    xuat();
                    break;
                case 3:
                    sapxep();
                    break;
                case 4:
                    ngaunhien();
                    break;
                case 5:
                    xoa();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh!");
                default:
                    break;
            }
        } while (chon != 0);
    }
    public static void main(String[] args) {
        bai5 ds1 = new bai5();
        ds1.menu();
    }
}
