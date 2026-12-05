package app.calculators;

import app.entities.Material;
import app.entities.OrderLine;

import java.util.ArrayList;
import java.util.List;

public class BeslagCalc {
    private static final String BESLAG_LEFT = "BESLAG_VENSTRE";
    private static final String BESLAG_RIGHT = "BESLAG_HOEJRE";
    Material materials;
    List<Material> beslagList = new ArrayList<>();

    public BeslagCalc(List<Material> materials){
        for (Material m : materials){
            if (m.getType()!=null && m.getType().equals(BESLAG_LEFT) || m.getType().equals(BESLAG_RIGHT)){
                beslagList.add(m);
            }
        }
    }
    public List<OrderLine> calcBeslag(int rafterCount){
        Material left = null;
        Material right = null;

        for (Material material : beslagList) {
            if (material.getType().equals(BESLAG_LEFT)) {
                left = material;
            } else if (material.getType().equals(BESLAG_RIGHT)) {
                right = material;
            }
        }
        List<OrderLine> lines = new ArrayList<>();
        lines.add(new OrderLine(left.getMaterialId(), rafterCount, "Universal beslag venstre"));
        lines.add(new OrderLine(right.getMaterialId(), rafterCount, "Universal beslag hoejre"));
        return lines;
    }
    }

