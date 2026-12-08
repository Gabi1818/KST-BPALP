package cz.upce.fei.cv11;

import cz.upce.fei.cv11.BinarniOperace;

public class Nasobeni implements BinarniOperace {

    @Override
    public double vypocitej(double prvniOperand, double druhyOperand) {
        return prvniOperand * druhyOperand;
    }
}