package com.tripfactory.visaCaseService.enums;

public enum Country {
    INDIA,
    USA,
    CANADA,
    AUSTRALIA,
    SINGAPORE,
    UK,
    VIETNAM,
    GERMANY,
    FRANCE,
    JAPAN,
    INDONESIA,
    THAILAND    ;

    public static Country fromString(String countryStr) {
            try {
                return Country.valueOf(countryStr.trim().toUpperCase());
            } catch (Exception e) {
                throw new IllegalArgumentException("Invalid destination country: " + countryStr);
            }
    }


    
}