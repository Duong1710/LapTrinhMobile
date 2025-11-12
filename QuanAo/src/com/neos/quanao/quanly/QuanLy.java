package com.neos.quanao.quanly;

import com.neos.quanao.giohang.GioHang;
import com.neos.quanao.khachhang.KhachHang;
import com.neos.quanao.sanpham.Ao;
import com.neos.quanao.sanpham.Quan;

public class QuanLy {
	private Quan[] dsQuan;
	private Ao[] dsAo;
	private KhachHang[] dsKhachHang;

	public Quan[] getDsQuan() {
		return dsQuan;
	}

	public void setDsQuan(Quan[] dsQuan) {
		this.dsQuan = dsQuan;
	}

	public Ao[] getDsAo() {
		return dsAo;
	}

	public void setDsAo(Ao[] dsAo) {
		this.dsAo = dsAo;
	}

	public KhachHang[] getDsKhachHang() {
		return dsKhachHang;
	}

	public void setDsKhachHang(KhachHang[] dsKhachHang) {
		this.dsKhachHang = dsKhachHang;
	}

	public void themSanPham(Ao ao) {
		// Thêm ao vào dsAo
	}

	public void themSanPham(Quan quan) {
		// Thêm quan vào dsQuan
	}

	public void xemDSSanPham() {
		// Duyệt từng dsQuan -> dsQuan[i].inTT();
		// Duyệt từng dsAo -> dsAo[i].inTT();
	}

	public void chinhSuaSP(String gTriMaSP) {

	}

	public void xoaSP(String maSPXoa) {
		// duyệt trong dsQuan nếu dsQuan[i].ma == maSPXoa
		// thì xóa khỏi dsQuan
		// duyệt trong dsQuan nếu dsAo[i].ma == maSPXoa
		// thì xóa khỏi dAo
	}

	public Ao[] timKiemAoTheoTen(String tenSP) {
		Ao[] dSachTimKiem = null;
		// tìm kiếm
		return dSachTimKiem;
	}

	public Ao[] timKiemAoTheoMa(String gTriMaSP) {
		Ao[] dSachTimKiem = null;
		// tìm kiếm
		return dSachTimKiem;
	}

	public Ao[] timKiemAoTheoGia(double gTriGiaSP) {
		Ao[] dSachTimKiem = null;
		// tìm kiếm
		return dSachTimKiem;
	}

	public Quan[] timKiemQuanTheoGia(double gTriGiaSP) {
		Quan[] dSachTimKiem = null;
		// tìm kiếm
		return dSachTimKiem;
	}

	public Quan[] timKiemQuanTheoTen(String tenSP) {
		Quan[] dSachTimKiem = null;
		// tìm kiếm
		return dSachTimKiem;
	}

	public Quan[] timKiemQuanTheoMa(String gTriMaSP) {
		Quan[] dSachTimKiem = null;
		// tìm kiếm
		return dSachTimKiem;
	}

	public KhachHang[] timKiemKHTheoTen(String gTriTen) {
		KhachHang[] dSachTimKiem = null;
		// tìm kiếm
		return dSachTimKiem;
	}

	public KhachHang[] timKiemKHTheoSDT(String gTriSdt) {
		KhachHang[] dSachTimKiem = null;
		// tìm kiếm
		return dSachTimKiem;
	}

	public void thongKeSPTheoLoai(String loaiSP) {
		// Duyệt từng KH trong dsKH
		// Lấy dsQuan, dsAo ứng với mỗi KH:
		// Ao[] dsAo = dsKH[i] -> gioHang -> dsAo
		// Quan[] dsQuan = dsKH[i] -> gioHang -> dsQuan

		// Duyệt trong dsAo, nếu dsAo[i].loai == loaiSP
		// => dsAo[i].inTT();

		// Duyệt trong dsQuan, nếu dsQuan[i].loai == loaiSP
		// => dsQuan[i].inTT();
	}

	public void thongKeSPTheoNgay(String gTriNgay) {

	}

	public void thongKeDoanhThuTheoNgay(String gTriNgay) {
		int soTien = 0;
		// Duyệt KH trong dsKH
		// Nếu dsKH[i] -> gioHang -> thoiGianThanhToan == ngay
		// => soTien += dsKH[i] -> gioHang -> tongTienTT();
	}

	public void capNhatTonKho(GioHang gioHang) {
		// Dựa vào gioHang -> dsQuan, gioHang -> dsAo
		// Quản lý sẽ cập nhật lại số lượng dsQuan, dsAo trong kho
		int tongSLQuanBan = 0;
		// Duyệt từng Quan trong gioHang -> dsQuan
		// tongSlQuanBan += gioHang -> dsQuan -> dsQuan[i] -> soLuong
		int tongSLAoBan = 0;
		// Duyệt từng Quan trong gioHang -> dsAo
		// tongSlQuanBan += gioHang -> dsAo -> dsAo[i] -> soLuong

		// Cập nhật lại số lượng Quan của QuanLy = dsQuan - tongSLQuanBan
		// Cập nhật lại số lượng Ao của QuanLy = dsAo - tongSLAoBan
	}

	public void themKhachHang(KhachHang khachHang) {
		 // Đưa khachHang vào dsKH khi mà KH đã thanhToanGioHang
	}
}
