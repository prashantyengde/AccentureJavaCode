package exam.accenture.javacode;

import java.io.*;
import java.math.*;

class FlightCalculationsService {

    public BigDecimal calculateTotalFuelConsumption(BigDecimal fuelConsumptionRate,
            BigDecimal distance, String scaleValue,
            String roundingModeValue) throws IOException {
    	System.out.println("calculateTotalFuelConsumption------");
        int scale = Integer.parseInt(scaleValue);
        RoundingMode roundingMode = RoundingMode.valueOf(roundingModeValue);
        
        return fuelConsumptionRate.multiply(distance)
                .setScale(scale, roundingMode);
    }

    public BigDecimal calculateTotalFuelCost(BigDecimal totalFuelConsumption,
            BigDecimal fuelCostPerGallon, String scaleValue,
            String roundingModeValue) throws IOException {
    	System.out.println("calculateTotalFuelCost-------------");
        int scale = Integer.parseInt(scaleValue);
        RoundingMode roundingMode = RoundingMode.valueOf(roundingModeValue);
        
        return totalFuelConsumption.multiply(fuelCostPerGallon)
                .setScale(scale, roundingMode);
    }

    public BigDecimal calculateAverageFuelEfficiency(BigDecimal distance,
            BigDecimal totalFuelConsumption, String scaleValue,
            String roundingModeValue) throws IOException {
     	System.out.println("calculateAverageFuelEfficiency-------------");
        int scale = Integer.parseInt(scaleValue);
        RoundingMode roundingMode = RoundingMode.valueOf(roundingModeValue);
        
        return distance.divide(totalFuelConsumption, scale, roundingMode);
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("distance Enter :");
        BigDecimal distance = new BigDecimal(br.readLine().trim());
        System.out.println("fuelConsumptionRate Enter :");
        BigDecimal fuelConsumptionRate = new BigDecimal(br.readLine().trim());
        System.out.println("fuelCostPerGallon Enter :");
        BigDecimal fuelCostPerGallon = new BigDecimal(br.readLine().trim());
        System.out.println("scaleValue Enter :");
        String scaleValue = br.readLine().trim();
        System.out.println("roundingModeValue Enter :");
        String roundingModeValue = br.readLine().trim();
        
        FlightCalculationsService service = new FlightCalculationsService();
        
        BigDecimal totalFuelConsumption = service.calculateTotalFuelConsumption(
                fuelConsumptionRate, distance, scaleValue, roundingModeValue);
        
        BigDecimal totalFuelCost = service.calculateTotalFuelCost(
                totalFuelConsumption, fuelCostPerGallon, scaleValue, roundingModeValue);
        
        BigDecimal averageFuelEfficiency = service.calculateAverageFuelEfficiency(
                distance, totalFuelConsumption, scaleValue, roundingModeValue);
        
        System.out.println("Total Fuel Consumption: " + totalFuelConsumption + " gallons");
        System.out.println("Total Fuel Cost: $" + totalFuelCost);
        System.out.println("Average Fuel Efficiency: " + averageFuelEfficiency + " MPG");
    }
    
    /*
     distance Enter :
15000
fuelConsumptionRate Enter :
0.04
fuelCostPerGallon Enter :
3.29
scaleValue Enter :
2
roundingModeValue Enter :
HALF_UP
calculateTotalFuelConsumption------
calculateTotalFuelCost-------------
calculateAverageFuelEfficiency-------------
Total Fuel Consumption: 600.00 gallons
Total Fuel Cost: $1974.00
Average Fuel Efficiency: 25.00 MPG


How it works with the example input:

Input: 1500.75, 0.04, 3.29, 2, HALF_UP
totalFuelConsumption = 1500.75 × 0.04 = 60.03 gallons
totalFuelCost = 60.03 × 3.29 = $197.50
averageFuelEfficiency = 1500.75 ÷ 60.03 = 25.00 MPG

     */
}