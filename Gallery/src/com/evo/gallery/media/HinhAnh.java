package com.evo.gallery.media;

public class HinhAnh extends Media {
	private String doPhanGiai;

	public String getDoPhanGiai() {
		return doPhanGiai;
	}

	public void setDoPhanGiai(String doPhanGiai) {
		this.doPhanGiai = doPhanGiai;
	}

	public HinhAnh(String id, String ten, String loai, double size, String doPhanGiai) {
		super(id, ten, loai, size);
		this.doPhanGiai = doPhanGiai;
	}

	public void thuPhong(double tyLe) {
		// Thu phóng hình ảnh tỷ lệ
	}

	public void xoay(int gocXoay) {
		// Xoay hình ảnh theo góc xoay
	}

	@Override
	public void inTT() {
		super.inTT();
		System.out.println("Độ phân giải: " + doPhanGiai);
	}
}
