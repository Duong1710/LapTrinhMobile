package com.evo.gallery.quanly;

import com.evo.gallery.album.Album;

public class QuanLy {
	private Album[] danhSachAlbum;

	public Album[] getDanhSachAlbum() {
		return danhSachAlbum;
	}

	public void setDanhSachAlbum(Album[] danhSachAlbum) {
		this.danhSachAlbum = danhSachAlbum;
	}

	public void taoAlbum(Album gTriAlbum) {
		// Tạo album
	}

	public void xoaAlbum(String maAlbum) {
		// Xóa album nếu biết mã album
	}

	public Album[] timKiemAlbumTheoTen(String tenAlbum) {
		Album[] dsAlbumTimDuoc = null;
		// Tìm kiếm album theo tên, danh sách album sẽ được trả về cho người dùng sau
		// khi tìm kiếm
		return dsAlbumTimDuoc;// Trả về danh sách album tìm được
	}

	public void thuPhongHATrongAlbum(double gTriTyLe, String gTRiIdHA, String gTriMaAlbum) {
		// Tìm Album -> maAlbum == gTriMaAlbum
		// Sai Album thực hiện thuPhongHinhAnh(gTriTyLe, gTriIdHA)
	}

	public void xoayHATrongAlbum(int gTriGocXoay, String gTRiIdHA, String gTriMaAlbum) {
		// Tìm Album -> maAlbum == gTriMaAlbum
		// Sai Album thực hiện xoayHinhAnh(gTriGocXoay, gTriIdHA)
	}

	public void hienThiDSAlbum() {
		// hiển thị d sách Album
	}
}
