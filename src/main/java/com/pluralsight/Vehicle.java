package com.pluralsight;

import java.time.LocalDate;

public class Vehicle extends Asset{
    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    @Override
    public double getValue(){
        double originalCost = getOriginalCost();
        double currentCost = 0;
        int currentYear = LocalDate.now().getYear();
        int vehicleAge = currentYear - year;
        double value = (originalCost * 0.03 * vehicleAge);

        if (vehicleAge <= 3) {
            currentCost = originalCost - (0.03 * originalCost);
        }else if (vehicleAge <= 6){
            currentCost = originalCost - (0.06 * originalCost);
        }else if (vehicleAge <= 10){
            currentCost = originalCost - (0.08 * originalCost);
        }else {
            currentCost = 1000.00;
        }

        if (odometer > 1000.00)




        // A car's value is determined as
// 0-3 years old - 3% reduced value of cost per year
// 4-6 years old - 6% reduced value of cost per year
// 7-10 years old - 8% reduced value of cost per year
// over 10 years old - $1000.00
// MINUS reduce final value by 25% if over 100,000 miles
// unless makeModel contains word Honda or Toyota





//        return getValue();
    }
}
