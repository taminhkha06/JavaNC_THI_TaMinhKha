/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Date;

/**
 *
 * @author ADMIN
 */
public class SanPham {
    

    public SanPham(String TenSP, int dongia, int maloai, String hinh, Date ngaycapnhat, boolean khuyenmai) {
        this.TenSP = TenSP;
        this.dongia = dongia;
        this.maloai = maloai;
        this.hinh = hinh;
        this.ngaycapnhat = ngaycapnhat;
        this.khuyenmai = khuyenmai;
    }

    public SanPham() {
    }

    public SanPham(int MaSP, String TenSP, int dongia, int maloai, String hinh, Date ngaycapnhat, boolean khuyenmai) {
        this.MaSP = MaSP;
        this.TenSP = TenSP;
        this.dongia = dongia;
        this.maloai = maloai;
        this.hinh = hinh;
        this.ngaycapnhat = ngaycapnhat;
        this.khuyenmai = khuyenmai;
    }

    @Override
    public String toString() {
        return "SanPham{" + "MaSP=" + MaSP + ", TenSP=" + TenSP + ", dongia=" + dongia + ", maloai=" + maloai + ", hinh=" + hinh + ", ngaycapnhat=" + ngaycapnhat + ", khuyenmai=" + khuyenmai + '}';
    }

    public int getMaSP() {
        return MaSP;
    }

    public void setMaSP(int MaSP) {
        this.MaSP = MaSP;
    }

    public String getTenSP() {
        return TenSP;
    }

    public void setTenSP(String TenSP) {
        this.TenSP = TenSP;
    }

    public int getDongia() {
        return dongia;
    }

    public void setDongia(int dongia) {
        this.dongia = dongia;
    }

    public int getMaloai() {
        return maloai;
    }

    public void setMaloai(int manloai) {
        this.maloai = manloai;
    }

    public String getHinh() {
        return hinh;
    }

    public void setHinh(String hinh) {
        this.hinh = hinh;
    }

    public Date getNgaycapnhat() {
        return ngaycapnhat;
    }

    public void setNgaycapnhat(Date ngaycapnhat) {
        this.ngaycapnhat = ngaycapnhat;
    }

    public boolean isKhuyenmai() {
        return khuyenmai;
    }

    public void setKhuyenmai(boolean khuyenmai) {
        this.khuyenmai = khuyenmai;
    }
    private int MaSP;
    private String TenSP;
    private int dongia;
    private int maloai;
    private String hinh;
    private Date ngaycapnhat;
    private boolean khuyenmai;
}
