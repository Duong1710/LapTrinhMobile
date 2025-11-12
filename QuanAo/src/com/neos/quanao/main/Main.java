package com.neos.quanao.main;

import com.neos.quanao.sanpham.Ao;
import com.neos.quanao.sanpham.Quan;

public class Main {
	public static void main(String[] args) {
		// Khởi tạo Quan, Ao
		Ao aoBo = new Ao("A154", "Áo khoác", "Áo Coolmate", "Áo da bò xịn", 500000, 200, "XL", 60.5, 95, 70, 100);
		aoBo.inTT();
		System.out.println("-------------------------------------");

		Quan quanDui = new Quan("Q458", "Quần đùi", "Quần Yody", "Quần đùi cotton, co dãn thoải mái", 110000, 500, "M",
				10, 105.5);
		quanDui.setDaiQuan(100.5);
		quanDui.inTT();
	}
}
