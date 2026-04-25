package SolidPrinciples;

public class OCP {
    //Open Closed Principle (OCP) states that software entities (classes, modules, functions, etc.) should be open for extension but closed for modification. This means that you should be able to add new functionality to a system without changing existing code, which helps to prevent bugs and maintain the integrity of the existing codebase.

    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();

        DiscountStrategy regular = new RegularDiscount();
        DiscountStrategy silver = new SilverDiscount();
        DiscountStrategy gold = new GoldDiscount();
        DiscountStrategy platinum = new PlatinumDiscount();
        DiscountStrategy employee = new EmployeeDiscount();

        double price = 100.0;
        System.out.println("Regular Price: $" + calculator.calculateDiscount(regular, price));
        System.out.println("Silver Price: $" + calculator.calculateDiscount(silver, price));
        System.out.println("Gold Price: $" + calculator.calculateDiscount(gold, price));
        System.out.println("Platinum Price: $" + calculator.calculateDiscount(platinum, price));
        System.out.println("Employee Price: $" + calculator.calculateDiscount(employee, price));

    }
}

interface DiscountStrategy {

    double calculateDiscount( double price);
}

class RegularDiscount implements DiscountStrategy{


    @Override
    public double calculateDiscount(double price) {
        return price;
    }
}

class SilverDiscount implements DiscountStrategy{

    @Override
    public double calculateDiscount( double price) {
        return price*0.9;
    }
}

class GoldDiscount implements DiscountStrategy{
    @Override
    public double calculateDiscount( double price) {
        return price*0.8;
    }
}
class PlatinumDiscount implements DiscountStrategy{


    @Override
    public double calculateDiscount( double price) {
        return price*0.7;
    }
}
class EmployeeDiscount implements DiscountStrategy{


    @Override
    public double calculateDiscount( double price) {
        return price*0.5;
    }

}
class DiscountCalculator{
    public double calculateDiscount(DiscountStrategy strategy , double price){
        return strategy.calculateDiscount(price);
    }
}