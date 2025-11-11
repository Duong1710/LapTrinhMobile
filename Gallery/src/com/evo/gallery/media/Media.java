package com.evo.gallery.media;

public abstract class Media {
	protected String id;
	protected String ten;
	protected String loai;
	protected double size;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	public String getLoai() {
		return loai;
	}

	public void setLoai(String loai) {
		this.loai = loai;
	}

	public double getSize() {
		return size;
	}

	public void setSize(double size) {
		this.size = size;
	}

	public Media(String id, String ten, String loai, double size) {
		this.id = id;
		this.ten = ten;
		this.loai = loai;
		this.size = size;
	}

	public void suaTen(String gTriTenMoi) {
		ten = gTriTenMoi;
	}

	public void inTT() {
		System.out.println("Id: " + id);
		System.out.println("Tên: " + ten);
		System.out.println("Loại ảnh: " + loai);
		System.out.println("Size: " + size);
	}
}
