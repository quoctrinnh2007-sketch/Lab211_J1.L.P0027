package model;

import java.io.Serializable;

public class Student implements Serializable {

    private String studentID;
    private String name;
    private String phoneNumber;
    private String email;
    private String mountainCode;
    private double tuitionFee;


    public Student() {
    }

    public Student(String studentID, String name, String phoneNumber, String email, String mountainCode, double tuitionFee) {
        this.studentID = studentID;
        setName(name);
        setPhoneNumber(phoneNumber);
        setEmail(email);
        setMountainCode(mountainCode);
        setTuitionFee(tuitionFee);
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMountainCode() {
        return mountainCode;
    }

    public void setMountainCode(String mountainCode) {
        this.mountainCode = mountainCode;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    @Override
    public String toString() {
        return String.format("| %-10s | %-20s | %-20s | %-11s | %-13s | %,11.0f |",
                studentID, name, email, phoneNumber, mountainCode, tuitionFee);
    }
}
