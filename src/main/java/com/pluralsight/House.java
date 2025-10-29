package com.pluralsight;

import java.awt.desktop.AboutEvent;

public class House extends Asset{
    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;

    public House(String description, String dateAcquired, double originalCost, String address, int condition, int squareFoot, int lotSize){
        super( description, dateAcquired, originalCost);
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCondition() {
        return condition;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }

    @Override
    public double getValue(){
        double houseValue = 0;
        double pricePerSquareFoot = 0;

        // A house's value is determined as
// $180.00 per square foot (excellent)
// $130.00 per square foot (good)
// $90.00 per square foot (fair)
// $80.00 per square foot (poor)
// PLUS 25 cents per square foot of lot size

        switch (condition) {
            case 1:
                houseValue = squareFoot * 180.00;
                System.out.println("Excellent");
                break;
            case 2:
                houseValue = squareFoot * 130.00;
                System.out.println("Good");
                break;
            case 3:
                houseValue = squareFoot * 90.00;
                System.out.println("Fair");
                break;
            case 4:
                houseValue = squareFoot * 80.00;
                System.out.println("poor");
                break;
            default:
                houseValue = 0;
                System.out.println("Unknown condition at this time.");
                break;
        }
        double lotValue = lotSize * 0.25;
        return houseValue + lotValue;
//        double value = (squareFoot * pricePerSquareFoot) + (lotSize * 0.25);
//        return value;

    }

}
