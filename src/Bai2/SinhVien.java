package Bai2;

public class SinhVien {
private int maSV;
private String hoTen;
private double diemLT,diemTH;
public SinhVien(int maSV, String hoTen, double diemLT, double diemTH) {
	super();
	this.maSV = maSV;
	this.hoTen = hoTen;
	this.diemLT = diemLT;
	this.diemTH = diemTH;
}
public SinhVien() {
	this.maSV = 1;
	this.hoTen = "Duong The Vinh";
	this.diemLT = 9;
	this.diemTH = 8;
}
public int getMaSV() {
	return maSV;
}
public void setMaSV(int ma) {
	if (ma>0) {
		this.maSV = ma;
	} else {
	this.maSV=0;

	}
	
}
public String getHoTen() {
	
	return hoTen;
}
public void setHoTen(String hoTen) {

    if (hoTen != null && !hoTen.trim().isEmpty()) {
        this.hoTen = hoTen;
    } else {
        this.hoTen = "Chưa xác định";
    }
}
public double getDiemLT() {
	return diemLT;
}
public void setDiemLT(double diemLT) {

    if (diemLT >= 0 && diemLT <= 10) {
        this.diemLT = diemLT;
    } else {
        this.diemLT = 0;
    }
}
public double getDiemTH() {
	return diemTH;
}
public void setDiemTH(double diemTH) {
	if (diemTH >= 0 && diemTH <= 10) {
        this.diemTH = diemTH;
    } else {
        this.diemTH = 0;
    }
}
public double diemTB() {
	return (diemLT+diemTH)/2;
}
public String toString() {

    return String.format(
            "%-10d %-30s %5.2f %5.2f %5.2f",
            maSV,
            hoTen,
            diemLT,
            diemTH,
            diemTB()
    );
}

}
