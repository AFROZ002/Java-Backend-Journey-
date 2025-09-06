package Week_1.constructor;


class  Car {
    String brand;
    int year;

    Car(String brand,int year){
        this.brand=brand;
        this.year=year;
    }

}

public class parametrized_constructor {
    public static void main(String[] args) {

        Car c1=new Car("BMW",2020);
        Car c2=new Car("MG",2024);

        System.out.println(c1.brand+" "+c1.year);
        System.out.println(c2.brand+" "+c2.year);


    }
}
