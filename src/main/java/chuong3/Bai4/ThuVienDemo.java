package chuong3.Bai4;

import java.util.Scanner;

public class ThuVienDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book s1 = new Book();
        s1.nhapThongTin(sc);
        s1.inTenSach();
        System.out.println("So sach con lai trong thu vien: "+ s1.tinhSoSachConLai());
    }
}
