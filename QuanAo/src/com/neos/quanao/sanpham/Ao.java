package com.neos.quanao.sanpham;
public class Ao extends SanPham {

	private double daiTay, vongNguc, vongEo, vongMong;

	public double getDaiTay() {
		return daiTay;
	}

	public void setDaiTay(double daiTay) {
		this.daiTay = daiTay;
	}

	public double getVongNguc() {
		return vongNguc;
	}

	public void setVongNguc(double vongNguc) {
		this.vongNguc = vongNguc;
	}

	public double getVongEo() {
		return vongEo;
	}

	public void setVongEo(double vongEo) {
		this.vongEo = vongEo;
	}

	public double getVongMong() {
		return vongMong;
	}

	public void setVongMong(double vongMong) {
		this.vongMong = vongMong;
	}

	public Ao(String ma, String loai, String ten, String moTa, int giaTien, int soLuong, String size, double daiTay,
			double vongNguc, double vongEo, double vongMong) {
		super(ma, loai, ten, moTa, giaTien, soLuong, size);
		this.daiTay = daiTay;
		this.vongNguc = vongNguc;
		this.vongEo = vongEo;
		this.vongMong = vongMong;
	}

	@Override
	public void inTT() {
		super.inTT();
		System.out.println("Dài tay: " + daiTay);
		System.out.println("Vòng ngực: " + vongNguc);
		System.out.println("Vòng eo: " + vongEo);
		System.out.println("Vòng mông: " + vongMong);
	}

}
