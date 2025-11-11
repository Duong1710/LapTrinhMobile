package com.evo.gallery.album;

import com.evo.gallery.media.HinhAnh;
import com.evo.gallery.media.Video;

public class Album {
	private String maAlbum;
	private String tenAlbum;
	private String ngayTao;
	private HinhAnh[] danhSachHinhAnh;
	private Video[] danhSachVideo;

	public String getMaAlbum() {
		return maAlbum;
	}

	public void setMaAlbum(String maAlbum) {
		this.maAlbum = maAlbum;
	}

	public String getTenAlbum() {
		return tenAlbum;
	}

	public void setTenAlbum(String tenAlbum) {
		this.tenAlbum = tenAlbum;
	}

	public String getNgayTao() {
		return ngayTao;
	}

	public void setNgayTao(String ngayTao) {
		this.ngayTao = ngayTao;
	}

	public HinhAnh[] getDanhSachHinhAnh() {
		return danhSachHinhAnh;
	}

	public void setDanhSachHinhAnh(HinhAnh[] danhSachHinhAnh) {
		this.danhSachHinhAnh = danhSachHinhAnh;
	}

	public Video[] getDanhSachVideo() {
		return danhSachVideo;
	}

	public void setDanhSachVideo(Video[] danhSachVideo) {
		this.danhSachVideo = danhSachVideo;
	}

	public Album(String maAlbum, String tenAlbum, String ngayTao) {
		this.maAlbum = maAlbum;
		this.tenAlbum = tenAlbum;
		this.ngayTao = ngayTao;
	}

	public void suaTenAlbum(String tenAlbumMoi) {
		// Sửa tên album
	}

	public void hienThiThongTinAlbum() {
		System.out.println("Mã album: " + maAlbum);
		System.out.println("Tên album: " + tenAlbum);
		System.out.println("Ngày tạo: " + ngayTao);
		System.out.println("Danh sách media: ....");
	}

	public void themMediaVaoAlbum(HinhAnh gTriHinhAnh) {
		// Thêm hình ảnh hoặc video vào một album nào đó
	}

	public void xoaHinhAnhTrongAlbum(String idHinhAnh) {
		// Xóa media trong album nếu biết id media
	}

	public void xoaVideoTrongAlbum(String idVideo) {
		// Xóa media trong album nếu biết id media
	}

	public HinhAnh[] timKiemHinhAnhTheoTen(String tenHinhAnh) {
		HinhAnh[] dsHinhAnhTimDuoc = null;
		// Tìm kiếm media theo tên, danh sách media sẽ được trả cho người dùng sau khi
		// tìm kiếm
		return dsHinhAnhTimDuoc;// Trả về danh sách media tìm được
	}

	public void thuPhongHinhAnh(double tyLe, String idHA) {
		// Tìm HinhAnh -> id == idHA. Sai HA thực hiện thuPhong(double tyLe)
	}

	public void xoayHinhAnh(int gocXoay, String idHA) {
		// Tìm HinhAnh -> id == idHA. Sai HA thực hiện xoay(int gocXoay)
	}

	public Video[] timKiemVideoTheoTen(String tenVideo) {
		Video[] dsVideoTimDuoc = null;
		// Tìm kiếm media theo tên, danh sách media sẽ được trả cho người dùng sau khi
		// tìm kiếm
		return dsVideoTimDuoc;// Trả về danh sách media tìm được
	}

	public Video[] timKiemVideoTheoId(String idVideo) {
		Video[] videoTimDuoc = null;
		// Tìm kiếm media theo id, trả về media tìm được
		return videoTimDuoc;// Trả về media tìm được
	}

	public void inTT() {
		System.out.println("Mã album: " + maAlbum);
		System.out.println("Tên album: " + tenAlbum);
		System.out.println("Ngày tạo: " + ngayTao);
		System.out.println("Danh sách media: ....");
	}
}
