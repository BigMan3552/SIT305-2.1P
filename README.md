# SIT305 2.1P

This is an Android application built to convert different types of conversions in a simple and user-friendly interface

The app supports:
    -Currency conversions (fixed 2026 rates)
    -Fuel efficiency and distance conversions
    -Temperature conversions

---

# Curreny Conversion
The app converts between:
    -USD
    -AUD
    -EUR
    -JPY
    -GBP 

All have fixed rates shown below:
    1 USD = 1.55 AUD
    1 USD = 0.92 EUR
    1 USD = 148.5 JPY
    1 USD = 0.78 GBP

Currency is converted to USD first then to the target Currency

---

# Fuel Efficency & Distance
Supported conversions:
    - Miles per Gallon (MPG) <-> Kilometers per Liter (km/L)
    - Gallons <-> Liters
    - Nautical Miles <-> Kilometers

Conversion rates used:
    - 1 MPG = 0.425 km/L
    - 1 Gallon - 3.785 Liters 
    - 1 Nautical Mile = 1.852 Kilometers

---

### Temperature Conversion
Supports:
- Celsius <-> Fahrenheit  
- Celsius <-> Kelvin  
- Fahrenheit <-> Kelvin  

Standard formulas are used for temperature conversions.

---

## How It Works
The user selects a desired conversion type and the available units update dynamically. For example if a user wants to convert celcius to fahrenheit they would click tempature and even if the selected units before were AUD and USD when you change the units it will only show the relevent units

After the user enters the unit they want to convert and the desired result, they enter a value and the app will calculate the result and display it instantly 

---

## How to Run
1. Open project in Android Studio
2. Build and run the app on an emulator or phyiscal device
3. Select a conversion type and to and from units
4. enter a value and press convert to see results

## Author 
Jake M Molnar