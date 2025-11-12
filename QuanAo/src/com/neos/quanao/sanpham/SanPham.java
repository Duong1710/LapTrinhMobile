package com.neos.quanao.sanpham;
public abstract class SanPham {
	protected String ma, loai, ten, moTa;
	protected int giaTien;
	protected int soLuong;
	protected String size;
	
	public String getMa() {
		return ma;
	}

	public void setMa(String ma) {
		this.ma = ma;
	}

	public String getLoai() {
		return loai;
	}

	public void setLoai(String loai) {
		this.loai = loai;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	public String getMoTa() {
		return moTa;
	}

	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}

	public int getGiaTien() {
		return giaTien;
	}

	public void setGiaTien(int giaTien) {
		this.giaTien = giaTien;
	}

	public int getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(int soLuong) {
		this.soLuong = soLuong;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public SanPham(String ma, String loai, String ten, String moTa, int giaTien, int soLuong, String size) {
		this.ma = ma;
		this.loai = loai;
		this.ten = ten;
		this.moTa = moTa;
		this.giaTien = giaTien;
		this.soLuong = soLuong;
		this.size = size;
	}

	public void inTT() {
		System.out.println("Mã sản phẩm: " + ma);
		System.out.println("Loại sản phẩm: " + loai);
		System.out.println("Tên sản phẩm: " + ten);
		System.out.println("Mô tả sản phẩm: " + moTa);
		System.out.println("Giá tiền: " + giaTien);
		System.out.println("Số lượng: " + soLuong);
		System.out.println("Size: " + size);
	}
	
}
