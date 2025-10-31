/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p0052;

import java.util.List;

/**
 *
 * @author ADMIN
 */
public class ManageEastAsiaCountries {

    static void displayMenu() {
        System.out.println("                            MENU                                 ");
        System.out.println("==================================================================");
        System.out.println("1. Enter the information for 11 countries in Southeast Asia.");
        System.out.println("2. Display the information of country you've just input");
        System.out.println("3. Search the information of country by user-entered name");
        System.out.println("4. Display the information of countries sorted name in ascending order");
        System.out.println("5. Exit.");
        System.out.println("==================================================================");

    }

    static void addCountriesInfomation(List<EastAsiaCountries> country) {
        // check size array less than 11 
        if (country.size() > 10) {
            System.out.println("size full . cannot add more country");
            return;
        }

        String countryCode = Validate.inputString("Enter code country: ", "input is empty.please try again").toUpperCase();
        // check code country elready exist 
        if (!Validate.checkCountryExist(country, countryCode)) {
            System.out.println("the country elready exist");
            return;
        }

        String countryName = Validate.inputString("Enter name of country:", "input is empty.please try again");
        if (!Validate.checkCountryNameExist(country, countryName)) {
            System.out.println("the country elready exist.Do you want to update ");
            System.out.println("1. YES");
            System.out.println("2. No");
            int option = Validate.option("enter your option", 2, 1);
            switch (option) {
                case 1:
                    deleteInfomationcountry(country, countryName);
                    String countryCodeUpdate = Validate.inputString("Enter code country: ", "input is empty.please try again").toUpperCase();
                    // check code country elready exist 
                    if (!Validate.checkCountryExist(country, countryCodeUpdate)) {
                        System.out.println("the country elready exist");
                        return;
                    }

                    String countryNameUpdate = Validate.inputString("Enter name of country:", "input is empty.please try again");
                    float totalArea = Validate.inputArea();
                    String countryTerrain = Validate.inputString("Enter terrain of country: ", "input is empty.please try again");

                    country.add(new EastAsiaCountries(countryCodeUpdate, countryNameUpdate, totalArea, countryTerrain));

                    break;
                case 2:

                    return;
            }
        } else {
            float totalArea = Validate.inputArea();
            String countryTerrain = Validate.inputString("Enter terrain of country: ", "input is empty.please try again");

            country.add(new EastAsiaCountries(countryCode, countryName, totalArea, countryTerrain));
        }
    }

    static void displayInformationJustInput(List<EastAsiaCountries> country) {
        // check array list is empty 
        if (country.isEmpty()) {
            System.out.println("Array is empty . no country information entered yet");
        } else {
            System.out.printf("%-20s%-20s%-20s%-20s\n", "ID", "Name", "Total Area", "Terrain");
            country.get(country.size() - 1).display();
        }
    }

    static void searchInformationByName(List<EastAsiaCountries> country) {
        String searchByName = Validate.inputString("Enter the name you want to search for: ", "input is empty.please try again");
        boolean check = false;
        // loop every contry in the array list 
        for (EastAsiaCountries eastAsiaCountries : country) {
            // check if search by name equal country name in array list 
            if (eastAsiaCountries.getCountryName().equalsIgnoreCase(searchByName)) {
                System.out.printf("%-20s%-20s%-20s%-20s\n", "ID", "Name", "Total Area", "Terrain");
                eastAsiaCountries.display();
                check = true;
            }
        }
        if (check == false) {
            System.out.println(" there is no information about the country you are looking for .");
        }
    }

    static void displayInformationSortedAcesndingByName(List<EastAsiaCountries> country) {
        // check array list is empty 
        if (country.isEmpty()) {
            System.out.println("Array is empty . no country information entered yet");
            return;
        }
        for (int i = 0; i < country.size(); i++) {
            for (int j = 0; j < country.size() - i - 1; j++) {
                if (country.get(i).getCountryName().compareToIgnoreCase(country.get(j + 1).getCountryName()) > 0) {
                    EastAsiaCountries result = country.get(j);
                    country.set(j, country.get(j + 1));
                    country.set(j + 1, result);
                }

            }

        }
        System.out.printf("%-20s%-20s%-20s%-20s\n", "ID", "Name", "Total Area", "Terrain");
        for (EastAsiaCountries eastAsiaCountries : country) {
            eastAsiaCountries.display();
        }
    }

    static void deleteInfomationcountry(List<EastAsiaCountries> countrieses, String countryCode) {

        // loop first to last index in array list 
        for (int i = 0; i < countrieses.size(); i++) {
            // check if country name euqal country name in array list 
            if (countrieses.get(i).getCountryName().equalsIgnoreCase(countryCode)) {
                countrieses.remove(i);
            }
        }
    }
}
