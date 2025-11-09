package iuh.fit.fe.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Model thuần dùng ở FE — không có annotation JPA
 * Chỉ dùng để map JSON từ API BE
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class NhaCungCap {

    private String maNCC;
    private String tenNCC;
    private String diaChi;
    private String soDienThoai;

    // Getters và Setters
    public String getMaNCC() {
        return maNCC;
    }

    public void setMaNCC(String maNCC) {
        this.maNCC = maNCC;
    }

    public String getTenNCC() {
        return tenNCC;
    }

    public void setTenNCC(String tenNCC) {
        this.tenNCC = tenNCC;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }
}
