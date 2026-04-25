package SolidPrinciples;

public class ISP {

    // Interface Segregation Principle (ISP) states that clients should not be forced to depend on interfaces they do not use.
    public static void main(String[] args) {

        PrinterHandler handler = new PrinterHandler();

        BasicPrinter basicPrinter = new BasicPrinter();
        ScannerPrinter scannerPrinter = new ScannerPrinter();
        OfficeMachine officeMachine = new OfficeMachine();

        handler.handlePrint(basicPrinter);
        handler.handlePrint(scannerPrinter);
        handler.handlePrint(officeMachine);

        handler.handleScan(scannerPrinter);
        handler.handleScan(scannerPrinter);

        handler.handleFax(officeMachine);


    }
}
interface Printable{
    void print();
}
interface Scannable{
    void scan();
}
interface Faxable{
    void fax();
}
class BasicPrinter implements Printable{
    @Override
    public void print() {
        System.out.println("Printing document...");
    }
}
class ScannerPrinter implements Printable, Scannable{
    @Override
    public void print() {
        System.out.println("Printing document...");
    }

    @Override
    public void scan() {
        System.out.println("Scanning document...");
    }
}
class OfficeMachine implements Printable, Scannable, Faxable{
    @Override
    public void print() {
        System.out.println("Printing document...");
    }

    @Override
    public void scan() {
        System.out.println("Scanning document...");
    }

    @Override
    public void fax() {
        System.out.println("Faxing document...");
    }
}
class PrinterHandler {
    public void handlePrint(Printable printer) {
        printer.print();
    }
    public void handleScan(Scannable scanner) {
        scanner.scan();
    }
    public void handleFax(Faxable faxMachine) {
        faxMachine.fax();
    }

}