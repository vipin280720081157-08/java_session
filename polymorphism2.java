class vehicle{
    void start(){
        System.out.println("Vehicle starts");
    }
}

class car extends vehicle{
    @Override
    void start(){
        System.out.println("Car starts");
    }
}


class bike extends vehicle{
    @Override
    void start(){
        System.out.println("Bike starts");
    }
}

class bus extends vehicle{
    @Override
    void start(){
        System.out.println("Bus starts");
    }
}

public class polymorphism2 {
    public static void main(String[] args){
        vehicle v1 = new car();
        v1.start();
        v1 = new bike();
        v1.start();
        v1 = new bus();
        v1.start();
    }
}
