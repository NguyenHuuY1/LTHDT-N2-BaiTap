package chuong2.Phan1;

public class bai1 {
    static class Point {
        int x;
        int y;

        public Point() {
            this.x = 0;
            this.y = 0;
        }

        public void ganGiaTri(int a, int b) {
            this.x = a;
            this.y = b;
        }

        public void di_chuyen(int dx, int dy) {
            this.x += dx;
            this.y += dy;
        }

        void hienthi() {
            System.out.print("Toa do:");
            System.out.print("(x,y)=(" + x + "," + y + ")\n");
        }
    }

    public static void main(String[] args) {
        Point d1 = new Point();
        d1.hienthi();
        d1.ganGiaTri(5, 06);
        d1.hienthi();
        d1.di_chuyen(7, 10);
        d1.hienthi();
        System.out.print("\n");

    }
}
