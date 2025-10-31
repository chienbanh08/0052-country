/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package p0052;

import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Validate {

    public static int inputOption(int min, int max) {
        Scanner sc = new Scanner(System.in);
        int inputOption;
        String input;
        // loop runs endlessly 
        while (true) {
            System.out.println("Enter your choice:");
            input = sc.nextLine().trim();
            // check input is empty 
            if (input.isEmpty()) {
                System.out.println("Input is empty. Please try agian");
                continue;
            }
            try {
                inputOption = Integer.parseInt(input);
                // check if option in range 
                if (inputOption >= 1 && inputOption <= 5) {
                    return inputOption;
                } else {
                    System.out.println("Input out range . choose oftion (1-5)");
                }
            } catch (NumberFormatException e) {
                System.out.println("input invalid .choose oftion (1-5) ");
            }
        }
    }

    public static String inputString(String message, String error) {
        Scanner sc = new Scanner(System.in);
        String inputString;
        // loop runs endlessly
        while (true) {
            System.out.println(message);
            inputString = sc.nextLine().trim();
            // check input isempty 
            if (inputString.isEmpty()) {
                System.out.println(error);
                continue;
            }
            return inputString;
        }
    }

    public static float inputArea() {
        Scanner sc = new Scanner(System.in);
        float inputArea;
        String input;
        // loop runs endlessly 
        while (true) {
            System.out.println("Enter total Area: ");
            input = sc.nextLine().trim();
            // check input is empty 
            if (input.isEmpty()) {
                System.out.println("Input is empty. Please try agian");
                continue;
            }
            try {
                inputArea = Float.parseFloat(input);
                // check if input less than or equal  0
                if (inputArea <= 0) {
                    System.out.println("Input invalid. enter nember greater than 0 ");
                }
                return inputArea;
            } catch (NumberFormatException e) {
                System.out.println("input invalid .enter nember greater than 0 ");
            }
        }
    }
//    public  static String inputSearchCountry(){
//        Scanner sc = new Scanner(System.in);
//        String inputSearchCountry;
//        // loop runs endlessly
//        while (true) {            
//            inputSearchCountry = sc.nextLine().trim();
//            // check input is empty 
//            if (inputSearchCountry.isEmpty()){
//                System.out.println("input is empty.please try again");
//                continue;
//            }
//            return inputSearchCountry;
//        }
//    }

    public static boolean checkCountryExist(List<EastAsiaCountries> country, String countryCode) {
        // for each browse country in array list 
        for (EastAsiaCountries eastAsiaCountries : country) {
            // check if input countrycode already exist in aaray list by removing any space 
            if (eastAsiaCountries.getCountryCode().replaceAll("\\s+", "").equalsIgnoreCase(countryCode.replaceAll("\\s+", ""))) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkCountryNameExist(List<EastAsiaCountries> country, String countryName) {
        // for each browse country in array list 
        for (EastAsiaCountries eastAsiaCountries : country) {
            // check if input countrycode already exist in aaray list by removing any space 
            if (eastAsiaCountries.getCountryName().replaceAll("\\s+", "").equalsIgnoreCase(countryName.replaceAll("\\s+", ""))) {
                return false;
            }
        }
        return true;
    }

    public static int option(String msg, int max, int min) {
        Scanner sc = new Scanner(System.in);

        String input;
        int oftion;
        // loop run end lessly 
        while (true) {
            System.out.println(msg);
            input = sc.nextLine().trim();
            // check input is empty 
            if (input.isEmpty()) {
                System.out.println("input empty ");
                continue;
            }
            try {
                oftion = Integer.parseInt(input);
                // check oftion of range choices 
                if (oftion >= min && oftion <= max) {
                    return oftion;
                } else {
                    System.out.println("plesase enter oftion [" + min + " - " + max + "] ");
                }
            } catch (NumberFormatException e) {
                System.out.println("input is invalid ");
            }
        }
    }
}
