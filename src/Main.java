import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Nhập phân số thứ nhất (a/b) ---");
        System.out.print("Nhập tử số (a): ");
        int a = scanner.nextInt();
        System.out.print("Nhập mẫu số (b): ");
        int b = scanner.nextInt();

        System.out.println("\n--- Nhập phân số thứ hai (c/d) ---");
        System.out.print("Nhập tử số (c): ");
        int c = scanner.nextInt();
        System.out.print("Nhập mẫu số (d): ");
        int d = scanner.nextInt();

        // Kiểm tra mẫu số khác 0
        if (b == 0 || d == 0) {
            System.out.println("\nLỗi: Mẫu số không được bằng 0!");
        } else {
            int tuSoMoi, mauSoMoi;

            // Xử lý riêng trường hợp cùng mẫu số
            if (b == d && a + c==b) {
                tuSoMoi = a + c; // Chỉ cộng tử số
                mauSoMoi = b;    // Giữ nguyên mẫu số
            } else {
                // Xử lý trường hợp khác mẫu số (nhân chéo)
                tuSoMoi = (a * d) + (c * b);
                mauSoMoi = b * d;
            }

            // In kết quả
            System.out.println("\n--- Kết quả ---");
            System.out.println("Tổng của hai phân số " + a + "/" + b + " và " + c + "/" + d + " là: " + tuSoMoi + "/" + mauSoMoi);
        }

        scanner.close();
    }
}