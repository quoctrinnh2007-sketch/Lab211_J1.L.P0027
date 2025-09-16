package model;

import java.io.Serializable;

public class Mountain implements Serializable {

    private String mountainCode;
    private String mountain;
    private String province;
    private String description;

    public Mountain() {}

    public Mountain(String mountainCode, String mountain, String province, String description) {
        setMountainCode(mountainCode);
        setMountain(mountain);
        setProvince(province);
        setDescription(description);
    }

    public String getMountainCode() {
        return mountainCode;
    }

    public void setMountainCode(String mountainCode) {
        this.mountainCode = mountainCode == null ? null : mountainCode.trim().toUpperCase();
    }

    public String getMountain() {
        return mountain;
    }

    public void setMountain(String mountain) {
        this.mountain = mountain == null ? null : mountain.trim();
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province == null ? null : province.trim();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    @Override
    public String toString() {
        return String.format("| %-6s | %-20s | %-15s | %-30s |",
            mountainCode, mountain, province, description);
    }
}
