package com.san.donorflw.donor.dto;

import javax.swing.*;

public class Donor {
    private String firstName;
    private String lastName;
    private int age;
    private String phoneNo;
    private String city;
    private String bloodGroup;
    private String lastBloodDonateDate;
    private int totalUnitDonated;
    private String donorId;


    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }


    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getLastBloodDonateDate() {
        return lastBloodDonateDate;
    }

    public void setLastBloodDonateDate(String lastBloodDonateDate) {
        this.lastBloodDonateDate = lastBloodDonateDate;
    }

    public int getTotalUnitDonated() {
        return totalUnitDonated;
    }

    public void setTotalUnitDonated(int totalUnitDonated) {
        this.totalUnitDonated = totalUnitDonated;
    }

    public String getDonorId(){
        return donorId;
    }

    public void setDonorId(String donorId){
        this.donorId = donorId;
    }
}
