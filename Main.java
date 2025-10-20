public class Main {
    public static void main(String[] args) {
        // пустое тело
    }
}

public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2010, "Black", 10000, "A123BC"),
            new Car(2, "Honda", "Accord", 2012, "White", 12000, "B234CD"),
            new Car(3, "Toyota", "Corolla", 2005, "Blue", 8000, "C345DE")
        };
        Car[] toyotas = getCarByBrend(cars, "Toyota");
        System.out.println("Toyota cars count: " + toyotas.length);
        Car[] oldToyotas = getCarByBrendAndYearOperational(cars, "Toyota", 10);
        System.out.println("Toyota cars older than 10 years: " + oldToyotas.length);
    }

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        return java.util.Arrays.stream(cars)
                .filter(car -> car.getBrand().equalsIgnoreCase(brend))
                .toArray(Car[]::new);
    }

    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int currentYear = java.time.Year.now().getValue();
        return java.util.Arrays.stream(cars)
                .filter(car -> car.getBrand().equalsIgnoreCase(brend) && (currentYear - car.getYear() > years))
                .toArray(Car[]::new);
    }
}

