package DTO;

import java.io.Serializable;
import java.util.Objects;

public class ContactDTO implements Serializable,Comparable<String> {

    private String Name;
    private String eMail;
    private long phno;
    private int age;

    public ContactDTO(String Name,String eMail,long phno, int age){
        this.age=age;
        this.Name=Name;
        this.eMail=eMail;
        this.phno=phno;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ContactDTO that = (ContactDTO) o;
        return phno == that.phno && age == that.age && Objects.equals(Name, that.Name) && Objects.equals(eMail, that.eMail);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Name, eMail, phno, age);
    }

    @Override
    public String toString() {
        return "ContactDTO{" +
                "Name='" + Name + '\'' +
                ", eMail='" + eMail + '\'' +
                ", phno=" + phno +
                ", age=" + age +
                '}';
    }

    @Override
    public int compareTo(String o) {
        return this.Name.compareTo(o);
    }
}
