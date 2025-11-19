package DTO;

import java.io.Serializable;
import java.util.Objects;

public class CoffeeLandDTO implements Serializable,Comparable<String> {

    private String SizeByAcre;
    private long TotalPlants;
    private int  Yeild;
    private int Expenditure;
    private String ProfitMade;
    private String FestilizerQuantityUsed;
    private String CoffeeLandResult;

    public CoffeeLandDTO(String SizeByAcre,long TotalPlants,int Yeild,int Expenditure,String ProfitMade,String FestilizerQuantityUsed,String CoffeeLandResult){
        this.CoffeeLandResult=CoffeeLandResult;
        this.Expenditure=Expenditure;
        this.SizeByAcre=SizeByAcre;
        this.ProfitMade=ProfitMade;
        this.TotalPlants=TotalPlants;
        this.Yeild=Yeild;
        this.FestilizerQuantityUsed=FestilizerQuantityUsed;
    }
    @Override
    public int compareTo(String o) {
        return this.SizeByAcre.compareTo(o);
    }

    @Override
    public String toString() {
        return "CoffeeLandDTO{" +
                "SizeByAcre='" + SizeByAcre + '\'' +
                ", TotalPlants=" + TotalPlants +
                ", Yeild=" + Yeild +
                ", Expenditure=" + Expenditure +
                ", ProfitMade='" + ProfitMade + '\'' +
                ", FestilizerQuantityUsed='" + FestilizerQuantityUsed + '\'' +
                ", CoffeeLandResult='" + CoffeeLandResult + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CoffeeLandDTO that = (CoffeeLandDTO) o;
        return TotalPlants == that.TotalPlants && Yeild == that.Yeild && Objects.equals(SizeByAcre, that.SizeByAcre) && Objects.equals(ProfitMade, that.ProfitMade) && Objects.equals(FestilizerQuantityUsed, that.FestilizerQuantityUsed) && Objects.equals(CoffeeLandResult, that.CoffeeLandResult);
    }

    @Override
    public int hashCode() {
        return Objects.hash(SizeByAcre, TotalPlants, Yeild, ProfitMade, FestilizerQuantityUsed, CoffeeLandResult);
    }
}
