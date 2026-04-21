
package com.mycompany.uts_pb02;

class FoodFactory {
    public static Food createFood(String type) {
        if (type.equalsIgnoreCase("1")) return new Pizza();
        if (type.equalsIgnoreCase("2")) return new Burger();
        if (type.equalsIgnoreCase("3")) return new Ramen();
        return null;
    }
}