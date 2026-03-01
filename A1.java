interface Vehicle
{
    void ChangeGear(int a);    
    void SpeedUp(int a);    
    void ApplyBrakes(int a);
}
class Bicycle implements Vehicle{
    int speed;
    int gear;

    @Override
    public void ChangeGear(int newGear){
        gear=newGear;
    }
    @Override
    public void SpeedUp(int increment){
        speed=speed+increment;
    }
    @Override
    public void ApplyBrakes(int decrement){
        speed=speed+decrement;  
}
public void printStates(){
    System.out.println("speed:" + speed +"gear" +gear);
}
}
class Car implements Vehicle{
    int speed;
    int gear;

    @Override
    public void ChangeGear(int newGear){
        gear=newGear;
    }
    @Override
    public void SpeedUp(int increment){
        speed=speed+increment;
    }
    @Override
    public void ApplyBrakes(int decrement){
        speed=speed+decrement;  
}
public void printStates(){
    System.out.println("speed:" + speed +"gear" +gear);
}
}
class Main2{
    public static void main(String []args){
        Bicycle bicycle=new Bicycle();
        bicycle.ChangeGear(6);
        bicycle.SpeedUp(3);
        bicycle.ApplyBrakes(2);

        System.out.println("Bicycle present state: ");
        bicycle.printStates();

        Car car = new Car();
        car.ChangeGear(7);
        car.SpeedUp(1);
        car.ApplyBrakes(3);

        System.out.println("Car present state:");
        car.printStates();
    }
}
