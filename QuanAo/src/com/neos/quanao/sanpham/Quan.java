package com.neos.quanao.sanpham;
public class Quan extends SanPham{
	

	private double rongTui, daiQuan;
	
	public double getRongTui() {
		return rongTui;
	}

	public void setRongTui(double rongTui) {
		this.rongTui = rongTui;
	}

	public double getDaiQuan() {
		return daiQuan;
	}

	public void setDaiQuan(double daiQuan) {
		this.daiQuan = daiQuan;
	}

	public Quan(String ma, String loai, String ten, String moTa, int giaTien, int soLuong, String size, double rongTui,
			double daiQuan) {
		super(ma, loai, ten, moTa, giaTien, soLuong, size);
		this.rongTui = rongTui;
		this.daiQuan = daiQuan;
	}	
	
	@Override
	public void inTT() {
		super.inTT();
		System.out.println("Rộng túi: " + rongTui);
		System.out.println("Dài quần: " + daiQuan);
	}

}
