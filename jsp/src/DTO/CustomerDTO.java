package DTO;

import java.io.Serializable;
import java.util.Objects;

public class CustomerDTO implements Serializable,Comparable<String> {
    private String name;
    private long mobile;
    private String CoffeeFlavour ;
    private String quantity;
    private boolean PaymentMode;

    public CustomerDTO(String name,long mobile,String CoffeeFlavour,String quantity,boolean PaymentMode){
        this.CoffeeFlavour=CoffeeFlavour;
        this.name=name;
        this.PaymentMode=PaymentMode;
        this.quantity=quantity;
        this.mobile=mobile;
    }
    @Override
    public int compareTo(String o) {
        return this.name.compareTo(o);
    }

    @Override
    public String toString() {
        return "CustomerDTO{" +
                "name='" + name + '\'' +
                ", mobile=" + mobile +
                ", CoffeeFlavour='" + CoffeeFlavour + '\'' +
                ", quantity='" + quantity + '\'' +
                ", PaymentMode=" + PaymentMode +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CustomerDTO that = (CustomerDTO) o;
        return mobile == that.mobile && PaymentMode == that.PaymentMode && Objects.equals(name, that.name) && Objects.equals(CoffeeFlavour, that.CoffeeFlavour) && Objects.equals(quantity, that.quantity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, mobile, CoffeeFlavour, quantity, PaymentMode);
    }
}
