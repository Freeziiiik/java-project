public class Main {
    public static void main(String[] args) {
        
        Car[] cars = new Car[3];
        cars[0] = new Car(1, "Lada", "Kalina", 2017, "Red", 120000, "B144CC" );
        cars[1] = new Car(2, "Porsche", "911TurboS", 2019, "Blue", 14000000, "A911TE" );
        cars[2] = new Car(3, "Tesla", "ModelX", 2021, "Green", 2120000, "M123HH" );

        
        String markForSearch = "Lada";
        Car[] Ladacars = getCarByMark(cars, markForSearch);
        
        System.out.println("Mark: " + markForSearch);
        for (Car car : Ladacars) {
            if (car != null) {
                System.out.println(car.getmodel());
            }
        }


        System.out.println("cars older 4 years: ");
        Car[] oldPorsche = getCarByMarkAndYearOperational(cars, "Porsche", 4);
        for (Car car : oldPorsche) {
            if (car != null) {
                System.out.println(car.getmodel() + " year:" + car.getyear());
            }
}

        
    }
    
    public static Car[] getCarByMark(Car[] cars, String brend) {
        int count = 0;
        for (Car car : cars) {
            if (car.getmark().equals(brend)) {
                count++;
            }
        }
        
        Car[] result = new Car[count];
        
        int index = 0;
        for (Car car : cars) {
            if (car.getmark().equals(brend)) {
                result[index] = car;
                index++;
            }
        }
        
        return result;
    }

    public static Car[] getCarByMarkAndYearOperational(Car[] cars, String brend, int years) {
        int year_now = 2025;
        
        int count = 0;
        for (Car car : cars) {
            if (car.getmark().equals(brend) && (year_now - car.getyear()) > years) {
                count++;
            }
        }
        
        Car[] result = new Car[count];
        
        int index = 0;
        for (Car car : cars) {
            if (car.getmark().equals(brend) && (year_now - car.getyear()) > years) {
                result[index] = car;
                index++;
            }
        }
        
        return result;
    

    }


}