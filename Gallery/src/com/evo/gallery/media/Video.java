package com.evo.gallery.media;

public class Video extends Media {
	private String thoiLuong;

	public String getThoiLuong() {
		return thoiLuong;
	}

	public void setThoiLuong(String thoiLuong) {
		this.thoiLuong = thoiLuong;
	}

	public Video(String id, String ten, String loai, double size, String thoiLuong) {
		super(id, ten, loai, size);
		this.thoiLuong = thoiLuong;
	}

	public void playVideo() {
		// Play video
	}

	@Override
	public void inTT() {
		super.inTT();
		System.out.println("Thời lượng: " + thoiLuong);
	}
}