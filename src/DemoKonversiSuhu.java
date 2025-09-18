/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
class DemoKonversiSuhu {
    public static void main(String[] args){
        KonversiSuhu2 konversi = new KonversiSuhu2();
        double suhuCelsius = 25.0;
        
        System.out.println("\n--- Konversi Suhu ---");
        System.out.println(suhuCelsius + "°C = " + konversi.celsiusToFahrenheit(suhuCelsius) + "°F");
        System.out.println(suhuCelsius + "°C = " + konversi.celsiusToReamur(suhuCelsius) + "°R");
        
        double suhuFahrenheit = 77.0;
        System.out.println(suhuFahrenheit + "°F = " + konversi.fahrenheitToReamur(suhuFahrenheit) + "°R");
    }
}
