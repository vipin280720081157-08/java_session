abstract class vehicle{
   abstract void start();     
}

class Car extends vehicle{
    @Override
    void start(){
        System.out.println("Car starts");
    }
}

class Bike extends vehicle{
    @Override
    void start(){
        System.out.println("Bike starts");
    }
}

class Bus extends vehicle{
    @Override
    void start(){
        System.out.println("Bus starts");
    }
}


class abstract01{
    public static void main(String[] args){
        Car v1 = new Car();
        v1.start();
        Bike v2 = new Bike();
        v2.start();
        
    }
}