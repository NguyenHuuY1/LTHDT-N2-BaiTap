package chuong2.Phan2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai5 {
    public static void main(String[] args) {
        int choose;
        Scanner sc = new Scanner(System.in);

        ArrayList<String> bai5 = new ArrayList<>();
        do {
            System.out.println("----------Menu-----------");
            System.out.println("1.Nhap danh sach va ho ten");
            System.out.println("2.Xuat thong tin danh sach ");
            System.out.println("3.Xuat danh sach ngau nhien");
            System.out.println("4.Sap xep danh sach");
            System.out.println("5.Tim va xoa ho ten nhap tu ban phim");
            System.out.println("0.Thoat");
            System.out.println("-------------------------------");
            System.out.print("Nhap lua chon: ");
            choose = sc.nextInt();
            sc.nextLine();
            switch (choose) {
                case 1:
                    System.out.println("---Nhap danh sach----");
                    System.out.print("Nhap so luong phan tu cua danh sach: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhap ho ten: ");
                        bai5.add(sc.nextLine());
                    }
                    break;

                case 2:
                    System.out.println("Danh sach:");
                    System.out.println(bai5);
                    break;

                case 3:
                    System.out.println("Xep danh sach ngau nhien:");
                    Collections.shuffle(bai5);
                    System.out.println(bai5);
                    break;
                case 4:
                    System.out.println("Sap xep danh sach giam dan:");
                    Collections.sort(bai5, Collections.reverseOrder());
                    System.out.println(bai5);
                    break;
                case 5:
                    System.out.println("Nhap ten muon xoa:");
                    String delete = sc.nextLine();
                    for (int i = 0; i < bai5.size(); i++) {
                        if (bai5.get(i).equals(delete)) {
                            bai5.remove(i);
                            break;
                        }
                    }
                    System.out.println("Danh sach sau khi xoa:");
                    System.out.println(bai5);
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;

                default:
                    break;
            }
        } while (choose != 0);
    }
}
