package model;

import java.text.NumberFormat;
import java.util.Locale;

public class StatisticalInfo {
    private String mountainCode;
    private int numOfStudents;
    private double totalCost; 

    public StatisticalInfo() {}

    public StatisticalInfo(String mountainCode, int numOfStudents, double totalCost) {
        this.mountainCode = mountainCode;
        this.numOfStudents = numOfStudents;
        this.totalCost = totalCost;
    }

    public String getMountainCode() {
        return mountainCode;
    }

    public void setMountainCode(String mountainCode) {
        this.mountainCode = mountainCode;
    }

    public int getNumOfStudents() {
        return numOfStudents;
    }

    public void setNumOfStudents(int numOfStudents) {
        this.numOfStudents = numOfStudents;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    // Tiện lợi: cộng thêm 1 student + học phí
    public void addStudent(double fee) {
        this.numOfStudents++;
        this.totalCost += fee;
    }

    @Override
    public String toString() {
        String formattedCost = NumberFormat.getInstance(new Locale("vi", "VN")).format(totalCost);
        return String.format("| %-11s | %-20d | %12s |", mountainCode, numOfStudents, formattedCost);
    }
}
