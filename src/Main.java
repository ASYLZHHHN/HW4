import java.util.Scanner;

// ===== 1) Общий интерфейс для всех транспортных средств =====
interface IVehicle {
    void drive();   // движение
    void refuel();  // заправка
}

// ===== 2) Конкретные транспортные средства =====

// --- Автомобиль ---
class Car implements IVehicle {
    private final String brand;      // марка
    private final String model;      // модель
    private final String fuelType;   // тип топлива (бензин/дизель/электро и т.д.)

    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void drive() {
        System.out.println("Car едет: " + brand + " " + model + " (" + fuelType + ")");
    }

    @Override
    public void refuel() {
        System.out.println("Car заправляется топливом: " + fuelType);
    }
}

// --- Мотоцикл ---
class Motorcycle implements IVehicle {
    private final String motoType;     // тип (спортивный/туристический)
    private final int engineVolume;    // объем двигателя (см³)

    public Motorcycle(String motoType, int engineVolume) {
        this.motoType = motoType;
        this.engineVolume = engineVolume;
    }

    @Override
    public void drive() {
        System.out.println("Motorcycle едет: тип=" + motoType + ", объем=" + engineVolume + "см³");
    }

    @Override
    public void refuel() {
        System.out.println("Motorcycle заправляется (обычно бензин).");
    }
}

// --- Грузовик ---
class Truck implements IVehicle {
    private final double capacityTons; // грузоподъемность (тонн)
    private final int axles;           // количество осей

    public Truck(double capacityTons, int axles) {
        this.capacityTons = capacityTons;
        this.axles = axles;
    }

    @Override
    public void drive() {
        System.out.println("Truck едет: грузоподъемность=" + capacityTons + "т, осей=" + axles);
    }

    @Override
    public void refuel() {
        System.out.println("Truck заправляется (обычно дизель).");
    }
}

// --- Новый тип: Автобус ---
class Bus implements IVehicle {
    private final int seats;       // количество мест
    private final String route;    // маршрут / назначение

    public Bus(int seats, String route) {
        this.seats = seats;
        this.route = route;
    }

    @Override
    public void drive() {
        System.out.println("Bus едет: мест=" + seats + ", маршрут=" + route);
    }

    @Override
    public void refuel() {
        System.out.println("Bus заправляется (дизель/газ/электро — зависит от модели).");
    }
}

// ===== 3) Абстрактная фабрика (Creator) =====
// Здесь объявлен фабричный метод createVehicle().
// Параметры можно передавать через конструктор фабрики (параметризация).
abstract class VehicleFactory {
    public abstract IVehicle createVehicle();
}

// ===== 4) Конкретные фабрики (Concrete Creators) =====

// Фабрика для Car (параметры храним в полях фабрики)
class CarFactory extends VehicleFactory {
    private final String brand;
    private final String model;
    private final String fuelType;

    public CarFactory(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle createVehicle() {
        return new Car(brand, model, fuelType);
    }
}

// Фабрика для Motorcycle
class MotorcycleFactory extends VehicleFactory {
    private final String motoType;
    private final int engineVolume;

    public MotorcycleFactory(String motoType, int engineVolume) {
        this.motoType = motoType;
        this.engineVolume = engineVolume;
    }

    @Override
    public IVehicle createVehicle() {
        return new Motorcycle(motoType, engineVolume);
    }
}

// Фабрика для Truck
class TruckFactory extends VehicleFactory {
    private final double capacityTons;
    private final int axles;

    public TruckFactory(double capacityTons, int axles) {
        this.capacityTons = capacityTons;
        this.axles = axles;
    }

    @Override
    public IVehicle createVehicle() {
        return new Truck(capacityTons, axles);
    }
}

// Фабрика для Bus
class BusFactory extends VehicleFactory {
    private final int seats;
    private final String route;

    public BusFactory(int seats, String route) {
        this.seats = seats;
        this.route = route;
    }

    @Override
    public IVehicle createVehicle() {
        return new Bus(seats, route);
    }
}

// ===== 5) Тестирование и динамическое создание по вводу пользователя =====
public class Main {

    // Вспомогательные методы безопасного ввода чисел
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число!");
            }
        }
    }

    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число (например 7.5)!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Выберите тип транспорта: car | motorcycle | truck | bus");
        System.out.print("Введите тип: ");
        String type = sc.nextLine().trim().toLowerCase();

        VehicleFactory factory;

        // Динамический выбор фабрики + запрос параметров у пользователя
        switch (type) {
            case "car": {
                System.out.print("Марка: ");
                String brand = sc.nextLine().trim();

                System.out.print("Модель: ");
                String model = sc.nextLine().trim();

                System.out.print("Тип топлива (бензин/дизель/электро): ");
                String fuel = sc.nextLine().trim();

                factory = new CarFactory(brand, model, fuel);
                break;
            }

            case "motorcycle": {
                System.out.print("Тип мотоцикла (спортивный/туристический): ");
                String motoType = sc.nextLine().trim();

                int volume = readInt(sc, "Объем двигателя (см³): ");

                factory = new MotorcycleFactory(motoType, volume);
                break;
            }

            case "truck": {
                double capacity = readDouble(sc, "Грузоподъемность (тонн): ");
                int axles = readInt(sc, "Количество осей: ");

                factory = new TruckFactory(capacity, axles);
                break;
            }

            case "bus": {
                int seats = readInt(sc, "Количество мест: ");
                System.out.print("Маршрут: ");
                String route = sc.nextLine().trim();

                factory = new BusFactory(seats, route);
                break;
            }

            default:
                System.out.println("Ошибка: неизвестный тип транспорта.");
                sc.close();
                return;
        }

        // Создаем транспорт через фабричный метод и тестируем функциональность
        IVehicle vehicle = factory.createVehicle();
        vehicle.drive();
        vehicle.refuel();

        sc.close();
    }
}
