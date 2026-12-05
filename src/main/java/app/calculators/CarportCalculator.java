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

    public List<OrderLine> calcPartsList(int widthCm, int lengthCm){
        List<OrderLine> lines = new ArrayList<>();
        BeamCalc beamCalc = new BeamCalc(materials);
        boolean joint = beamCalc.hasJoint(lengthCm);


        lines.addAll(beamCalc.calcBeams(lengthCm));
        lines.addAll(new RafterCalc(materials).calcRafter(widthCm, lengthCm));
        lines.addAll(new PostCalc(materials).calcPosts(lengthCm, joint));


        return lines;
    }





}
