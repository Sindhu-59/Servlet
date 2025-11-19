package DTO;

import java.io.Serializable;
import java.util.Objects;

public class CaffeteriaDTO implements Serializable,Comparable<String> {
    private String name;
    private String location;
    private String Type;
    private double price ;
    private String FranchiseName;
    private int GstNo;

    public CaffeteriaDTO(String name,String location,String Type, double price,String FranchiseName, int GstNo){
        this.FranchiseName=FranchiseName;
        this.GstNo=GstNo;
        this.name=name;
        this.Type=Type;
        this.location=location;
        this.price=price;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CaffeteriaDTO that = (CaffeteriaDTO) o;
        return Double.compare(price, that.price) == 0 && GstNo == that.GstNo && Objects.equals(name, that.name) && Objects.equals(location, that.location) && Objects.equals(Type, that.Type) && Objects.equals(FranchiseName, that.FranchiseName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, location, Type, price, FranchiseName, GstNo);
    }

    @Override
    public int compareTo(String o) {
        return this.name.compareTo(o);
    }
}
