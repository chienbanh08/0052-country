/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p0052;

/**
 *
 * @author ADMIN
 */
public class EastAsiaCountries extends Country{
    private String countryTerrain;

    public EastAsiaCountries( String countryCode, String countryName, float totalArea,String countryTerrain) {
        super(countryCode, countryName, totalArea);
        this.countryTerrain = countryTerrain;
    }

    public String getCountryTerrain() {
        return countryTerrain;
    }

    public void setCountryTerrain(String countryTerrain) {
        this.countryTerrain = countryTerrain;
    }
    public void display(){
        System.out.printf("%-20s%-20s%-20.1f%-20s\n",getCountryCode(),getCountryName(),getTotalArea(),getCountryTerrain());
    }
}
