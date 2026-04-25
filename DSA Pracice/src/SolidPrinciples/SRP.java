package SolidPrinciples;

public class SRP {

    //Single Responsibility Principle (SRP) states that a class should have only one reason to change, meaning it should have only one responsibility or job. This principle helps in making the code more maintainable and easier to understand.
    public static void main(String[] args) {

    }
}
class Invoice {
    private String itemName;
    private int quantity;
    private double pricePerUnit;

    public Invoice(String itemName, int quantity, double pricePerUnit) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }
}
class payRollService {
public  double calculateTotal(Invoice invoice) {
        return invoice.getQuantity() * invoice.getPricePerUnit();
    }
}
class InvoicePrinter {
    private final payRollService payRollService=new payRollService();
    public void printInvoice(Invoice invoice) {
        System.out.println("Item: " + invoice.getItemName());
        System.out.println("Qty: " + invoice.getQuantity());
        System.out.println("Total: $" + payRollService.calculateTotal(invoice));
    }
}

class InvoiceSaver {
    public void saveToFile(Invoice invoice) {
        System.out.println("Saving invoice for " + invoice.getItemName() + " to invoice.txt...");
    }
}
