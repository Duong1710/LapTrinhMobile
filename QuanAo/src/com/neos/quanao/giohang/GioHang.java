package com.neos.quanao.giohang;
import java.util.Calendar;
import com.neos.quanao.quanly.QuanLy;
import com.neos.quanao.sanpham.Ao;
import com.neos.quanao.sanpham.Quan;
public class GioHang {
	private static final String CHUA_THANH_TOAN = "Chưa thanh toán";
	private static final String DA_THANH_TOAN = "Đã thanh toán";
	private Quan[] dSachQuan;
	private Ao[] dSachAo;
	private String thoiGianTao;
	private String trangThai;
	private String thoiGianThanhToan;

	public Quan[] getdSachQuan() {
		return dSachQuan;
	}

	public void setdSachQuan(Quan[] dSachQuan) {
		this.dSachQuan = dSachQuan;
	}

	public Ao[] getdSachAo() {
		return dSachAo;
	}

	public void setdSachAo(Ao[] dSachAo) {
		this.dSachAo = dSachAo;
	}

	public String getThoiGianTao() {
		return thoiGianTao;
	}

	public void setThoiGianTao(String thoiGianTao) {
		this.thoiGianTao = thoiGianTao;
	}

	public String getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}

	public String getThoiGianThanhToan() {
		return thoiGianThanhToan;
	}

	public void setThoiGianThanhToan(String thoiGianThanhToan) {
		this.thoiGianThanhToan = thoiGianThanhToan;
	}

	public static String getChuaThanhToan() {
		return CHUA_THANH_TOAN;
	}

	public static String getDaThanhToan() {
		return DA_THANH_TOAN;
	}

	public GioHang() {
		// Cách lấy trong Java cũ
		Calendar cal = Calendar.getInstance();
		int day = cal.get(Calendar.DAY_OF_MONTH);
		int month = cal.get(Calendar.MONTH) + 1;
		int year = cal.get(Calendar.YEAR);
		this.thoiGianTao = day + "/" + month + "/" + year;
		this.trangThai = CHUA_THANH_TOAN;
	};

	// Câu hỏi vì sao ko nạp chồng phương thức themSP - có phải do code
	// xử lí bên trong khác nhau?
	public void themSP(Ao gTriAo) {
		// thêm vào danh sách áo
	}

	public void themSP(Quan gTriQuan) {
		// thêm vào danh sách quần
	}

	public void xoaSanPham(String maSPXoa) {
		// duyệt trong dsQuan, nếu dsQuan[i].ma == maSPXoa thì xóa khỏi dsQuan
		// duyệt trong dsAo, nếu dsAo[i].ma == maSPXoa thì xóa khỏi dsAo
	}

	public Ao[] timKiemAo(String ten) {
		Ao[] dSachAoTimDuoc = null;
		// Tìm kiếm theo tên
		return dSachAoTimDuoc;
	}

	public Quan[] timKiemQuan(String ten) {
		Quan[] dSachQuanTimDuoc = null;
		// Tìm kiếm theo tên
		return dSachQuanTimDuoc;
	}

	public void thanhToan(QuanLy quanLy) {
		int soTienTT = tongTienThanhToan();
		System.out.println("Số tiền thanh toán: " + soTienTT);
		trangThai = DA_THANH_TOAN;
		Calendar cal = Calendar.getInstance();
		int day = cal.get(Calendar.DAY_OF_MONTH);
		int month = cal.get(Calendar.MONTH) + 1;
		int year = cal.get(Calendar.YEAR);
		this.thoiGianThanhToan = day + "/" + month + "/" + year;
		// đồng thời số lượng của từng sp phải dc cập nhật lại vs người quản lý
		quanLy.capNhatTonKho(this); // this là GioHang
	}

	public int tongTienThanhToan() {
		int soTienTT = 0;
		// duyệt trong dsQuan, nếu dsQuan[i].ma == maSPTT thì dsQuan[i].inTT()
		// soTienTT += dsQuan.gia
		// duyệt trong dsAo, nếu dsAo[i].ma == maSPTT thì dsAo[i].inTT()
		// soTienTT += dsAo.gia
		return soTienTT;
	}

	public void inTT() {
		System.out.println("Thời gian tạo: " + thoiGianTao);
		System.out.println("Trạng thái: " + trangThai);
		// Duyệt dsQuan -> sai dsQuan[i] -> inTT()
		// Duyệt dsAo -> sai dsAo[i] -> inTT()
	}
}
