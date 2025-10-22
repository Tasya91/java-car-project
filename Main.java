import java.util.ArrayList;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {
        // Создаем массив машин для тестирования
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Black", 25000.0, "AB123CD"),
            new Car(2, "Honda", "Civic", 2019, "White", 22000.0, "EF456GH"),
            new Car(3, "Toyota", "Corolla", 2021, "Red", 20000.0, "IJ789KL"),
            new Car(4, "BMW", "X5", 2018, "Blue", 45000.0, "MN012OP"),
            new Car(5, "Toyota", "RAV4", 2015, "Silver", 18000.0, "QR345ST")
        };

        // Тестируем метод getCarByBrend
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Машины марки Toyota:");
        for (Car car : toyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear());
        }

        System.out.println("\n--- Тестирование нового метода ---");

        // Тестируем метод getCarByBrendAndYearOperational
        Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 3);
        System.out.println("Машины Toyota эксплуатирующиеся более 3 лет:");
        for (Car car : oldToyotaCars) {
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            int yearsInUse = currentYear - car.getYear();
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear() + 
                             " (лет эксплуатации: " + yearsInUse + ")");
        }
    }

    // Метод для поиска машин по марке
    public static Car[] getCarByBrend(Car[] cars, String brend) {
        ArrayList<Car> resultList = new ArrayList<>();
        
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                resultList.add(car);
            }
        }
        
        // Возвращаем массив (пустой, если нет совпадений)
        return resultList.toArray(new Car[0]);
    }

    // Метод для поиска машин по марке и годам эксплуатации
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        ArrayList<Car> resultList = new ArrayList<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                int yearsInUse = currentYear - car.getYear();
                if (yearsInUse > years) {
                    resultList.add(car);
                }
            }
        }
        
        return resultList.toArray(new Car[0]);
    }
}