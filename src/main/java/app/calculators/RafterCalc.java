package app.calculators;

public class RafterCalc {

    int max_spacing_mm;


    public int rafterCount(int carportlengthMm){
        int raftercount = carportlengthMm / max_spacing_mm;
        return raftercount;
    }

    public double calcRafterSpacing(int carportlengthMm){

        return (double) carportlengthMm /rafterCount(carportlengthMm);
    }





}
