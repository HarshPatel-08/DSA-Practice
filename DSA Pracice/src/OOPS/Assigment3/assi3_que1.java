package OOPS.Assigment3;

public class assi3_que1 {
    public static void main(String[] args) {

        bike b1 = new bike();
        b1.ChangeGear(1);
        b1.ChangeGear(5);

        bicycle bi1 = new bicycle();
        bi1.ChangeGear(1);
        bi1.ChangeGear(3);

        car c1=new car();
        c1.ChangeGear(1);
        c1.ChangeGear(6);
    }
}
interface Vehicles{
    public void ChangeGear(int NewGear);
}
class bike implements Vehicles{
    final int MaxGear=4;

    @Override

    public void ChangeGear(int NewGear){
        if(NewGear>=1 && NewGear <= MaxGear){
            System.out.println("Bike Gear Change Successful "+ NewGear);
        }else {
            System.out.println("Invalid Bike gear Max Bike Gear is : "+MaxGear);
        }
    }
}
class bicycle implements Vehicles{
    final int MaxGear=2;

    @Override

    public void ChangeGear(int NewGear){
        if(NewGear>=1 && NewGear<=MaxGear){
            System.out.println("Bicycle Gear Change Successful " +NewGear);
        }
        else{
            System.out.println("Invalid Bicycle gear Max Bicycle Gear is : "+MaxGear);
        }
    }
}
class car implements Vehicles{
    final int MaxGear=5;

    @Override

    public void ChangeGear(int NewGear){
        if(NewGear>=1 && NewGear<=MaxGear){
            System.out.println("Car Gear Change Successful " +NewGear);
        }
        else{
            System.out.println("Invalid Car gear Max Car Gear is : "+MaxGear);
        }
    }
}