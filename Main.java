/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package p0052;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here\
        List<EastAsiaCountries> countries = new ArrayList<>();
        // loop runs endlessly 
        while (true) {
            // step 1 : display menu 
            ManageEastAsiaCountries.displayMenu();
            // step 2 : user enter input your oftion 1 - 5
            int choice = Validate.inputOption(1, 5);
            switch (choice) {
                case 1:
                    ManageEastAsiaCountries.addCountriesInfomation(countries);
                    break;
                case 2:
                    ManageEastAsiaCountries.displayInformationJustInput(countries);
                    break;
                case 3:
                    ManageEastAsiaCountries.searchInformationByName(countries);
                    break;
                case 4:
                    ManageEastAsiaCountries.displayInformationSortedAcesndingByName(countries);
                    break;
                case 5:

                    System.out.println("Exit successfuly");
                    return;

            }
        }

    }

}
