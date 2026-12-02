package app.calculators;

import app.entities.Material;
import app.entities.OrderLine;

import java.util.ArrayList;
import java.util.List;


public class CarportCalculator {
    private final List<Material> materials;

    public CarportCalculator(List<Material> materials){
        this.materials = materials;
    }

    public List<OrderLine> calcPartsList(int widthCm, int length){
        List<OrderLine> lines = new ArrayList<>();
        lines.addAll(new BeamCalc(materials).calcBeams(length));
        lines.addAll(new RafterCalc(materials).calcRafter(widthCm,length));
        lines.addAll(new PostCalc(materials).calcPosts(length));


        return lines;
    }





}
