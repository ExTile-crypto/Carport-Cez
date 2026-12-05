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
        BeamCalc beamCalc = new BeamCalc(materials);
        boolean joint = beamCalc.hasJoint(length);


        lines.addAll(beamCalc.calcBeams(length));
        lines.addAll(new RafterCalc(materials).calcRafter(widthCm,length));
        lines.addAll(new PostCalc(materials).calcPosts(length, joint));


        return lines;
    }





}
