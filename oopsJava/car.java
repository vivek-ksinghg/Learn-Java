package oopsJava;
public class car {
    public static void main(String[] args) {
        brand cars=new brand();
        brand bod=new brand();
        System.out.println("car's company  name:"+cars.name);
        System.out.println("car's model:"+cars.model);
        System.out.println("car's milage in KM:"+cars.milage);

        bod.name="mahindra";
        bod.model=2020;
        bod.milage=10.9;
        System.out.println("car's company  name:"+bod.name);
        System.out.println("car's model:"+bod.model);
        System.out.println("car's milage in KM:"+bod.milage);

      
        
    }
    
}
class brand{
    String name="TATA";
    int model=2019;
double milage=9.5;
}
