package com.xworkz.matrimony;

import java.util.Objects;

public class MatrimonyDTO {

    private String Email;
    private String Gender;
    private String For;
    private String DOB;
    private String MotherTongue;
    private String Religion;
    private String MartialStatus;
    private int Height;

    public MatrimonyDTO(String Email,String Gender,String For,String DOB,String MotherTongue,String Religion,String MartialStatus, int Height){
        this.Email=Email;
        this.DOB=DOB;
        this.Height=Height;
        this.For=For;
        this.Religion=Religion;
        this.MartialStatus=MartialStatus;
        this.MotherTongue=MotherTongue;
        this.Gender=Gender;
    }

    @Override
    public String toString() {
        return "MatrimonyDTO{" +
                "Email='" + Email + '\'' +
                ", Gender='" + Gender + '\'' +
                ", For='" + For + '\'' +
                ", DOB='" + DOB + '\'' +
                ", MotherTongue='" + MotherTongue + '\'' +
                ", Religion='" + Religion + '\'' +
                ", MartialStatus='" + MartialStatus + '\'' +
                ", Height=" + Height +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MatrimonyDTO that = (MatrimonyDTO) o;
        return Height == that.Height && Objects.equals(Email, that.Email) && Objects.equals(Gender, that.Gender) && Objects.equals(For, that.For) && Objects.equals(DOB, that.DOB) && Objects.equals(MotherTongue, that.MotherTongue) && Objects.equals(Religion, that.Religion) && Objects.equals(MartialStatus, that.MartialStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Email, Gender, For, DOB, MotherTongue, Religion, MartialStatus, Height);
    }
}
