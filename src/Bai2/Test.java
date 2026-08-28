package Bai2;
import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		SinhVien sv1 = new SinhVien(1,"Duong The Vinh",8.5,7);
		SinhVien sv2 = new SinhVien(2,"Henry",9.5,10);
		SinhVien sv3 = new SinhVien();
		
		System.out.print("Nhap ma sinh vien: ");
		int maSV = scanner.nextInt();
		scanner.nextLine();
		
		System.out.print("Nhap ho ten: ");
		String hoTen = scanner.nextLine();
		
		System.out.print("Nhap diem ly thuyet: ");
		double diemLT = scanner.nextDouble();
		
		System.out.print("Nhap diem thuc hanh: ");
		double diemTH = scanner.nextDouble();
		
		sv3.setMaSV(maSV);
        sv3.setHoTen(hoTen);
        sv3.setDiemLT(diemLT);
        sv3.setDiemTH(diemTH);
        
        System.out.println();
        System.out.println("DANH SÁCH SINH VIÊN");

        System.out.printf(
                "%-10s %-30s %5s %5s %5s%n",
                "MSSV",
                "Họ tên",
                "LT",
                "TH",
                "TB"
        );
        
        System.out.println(
                "------------------------------------------------------------------"
        );

        System.out.println(sv1);
        System.out.println(sv2);
        System.out.println(sv3);

        
        sv3 = new SinhVien(
                maSV,
                hoTen,
                diemLT,
                diemTH
        );
        System.out.println();
        System.out.println("SV3 sau khi khởi tạo lại bằng constructor:");

        System.out.println(
                sv3
        );


        scanner.close();
		
	}

}
