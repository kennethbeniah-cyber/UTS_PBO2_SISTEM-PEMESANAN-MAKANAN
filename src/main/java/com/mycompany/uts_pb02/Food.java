
package com.mycompany.uts_pb02;

// Interface Produk
interface Food {
    String getName();
    double getPrice();
}

// Concrete Products
class Pizza implements Food {
    public String getName() { return "Pizza"; }
    public double getPrice() { return 50000; }
}

class Burger implements Food {
    public String getName() { return "Burger"; }
    public double getPrice() { return 25000; }
}

class Ramen implements Food {
    public String getName() { return "Ramen"; }
    public double getPrice() { return 35000; }
}