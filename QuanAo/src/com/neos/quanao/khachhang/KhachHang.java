package com.neos.quanao.khachhang;

import com.neos.quanao.giohang.GioHang;
import com.neos.quanao.quanly.QuanLy;
import com.neos.quanao.sanpham.Ao;
import com.neos.quanao.sanpham.Quan;

public class KhachHang {
	private String ma, hoTen, sdt, diaChi, email;
	private GioHang gioHang;

// Phương thức
	
	public KhachHang(String ma, String hoTen, String sdt, String diaChi, String email) {
		this.ma = ma;
		this.hoTen = hoTen;
		this.sdt = sdt;
		this.diaChi = diaChi;
		this.email = email;

		// Khởi tạo giỏ hàng
		gioHang = new GioHang();
	}

	public String getMa() {
		return ma;
	}

	public void setMa(String ma) {
		this.ma = ma;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getSdt() {
		return sdt;
	}

	public void setSdt(String sdt) {
		this.sdt = sdt;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public GioHang getGioHang() {
		return gioHang;
	}

	public void setGioHang(GioHang gioHang) {
		this.gioHang = gioHang;
	}

	public void xemTTGioHang() {
		System.out.println("Thông tin giỏ hàng:");
		gioHang.inTT();

	}

	// Câu hỏi vì sao ko nạp chồng phương thức themSPVaoGH
	public void themSPVaoGH(Ao ao) {
		gioHang.themSP(ao);
	}

	public void themSPVaoGH(Quan quan) {
		gioHang.themSP(quan);
	}

	public void xoaSanPhamKhoiGioHang(String maSPXoa) {
		gioHang.xoaSanPham(maSPXoa);
	}


	public void thanhToanGioHang(QuanLy quanLy) {
		gioHang.thanhToan(quanLy);
		// Thông tin khách hàng sẽ đc lưu lại trong ds KH của quản lý
		//Làm sau!!!
		quanLy.themKhachHang(this);
	}
	
	public Ao[] timKiemAo(String tenAo, QuanLy quanLy) {
		// tìm kiếm áo trong ds áo của quản lý
		Ao[] dSach = quanLy.timKiemAoTheoTen(tenAo);
		return dSach;
	}

	public Quan[] timKiemQuan(String tenQuan, QuanLy quanLy) {
		// tìm kiếm quần trong ds quan của quản lý
		Quan[] dSach = quanLy.timKiemQuanTheoTen(tenQuan);
		return dSach;
	}
	
	public void xemDSSanPham(QuanLy quanLy) {
		quanLy.xemDSSanPham();
	}
	public void inTT() {
		System.out.println("Thông tin KH:");
		System.out.println("Mã: " + ma);
		System.out.println("Tên: " + hoTen);
		System.out.println("SĐT: " + sdt);
		System.out.println("Địa chỉ: " + diaChi);
		System.out.println("Email: " + email);

		gioHang.inTT();
	}
}
