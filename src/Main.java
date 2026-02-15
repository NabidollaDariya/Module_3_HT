import java.util.Scanner;

interface IVehicle {
    void Drive();
    void Refuel();
}

class Car implements IVehicle {
    private String brand;
    private String model;
    private String fuelType;

    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void Drive() {
        System.out.println("Автомобиль " + brand + " " + model + " едет по дороге.");
    }

    @Override
    public void Refuel() {
        System.out.println("Заправляем автомобиль топливом: " + fuelType);
    }
}

class Motorcycle implements IVehicle {
    private String type;
    private int engineCapacity;

    public Motorcycle(String type, int engineCapacity) {
        this.type = type;
        this.engineCapacity = engineCapacity;
    }

    @Override
    public void Drive() {
        System.out.println("Мотоцикл (" + type + ", " + engineCapacity + "cc) мчится по трассе.");
    }

    @Override
    public void Refuel() {
        System.out.println("Заправляем мотоцикл бензином.");
    }
}

class Truck implements IVehicle {
    private int capacity;
    private int axles;

    public Truck(int capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public void Drive() {
        System.out.println("Грузовик с грузоподъемностью " + capacity + " тонн и " + axles + " осями перевозит груз.");
    }

    @Override
    public void Refuel() {
        System.out.println("Заправляем грузовик дизельным топливом.");
    }
}

class Bus implements IVehicle {
    private int seats;
    private String route;

    public Bus(int seats, String route) {
        this.seats = seats;
        this.route = route;
    }

    @Override
    public void Drive() {
        System.out.println("Автобус на маршруте " + route + " перевозит " + seats + " пассажиров.");
    }

    @Override
    public void Refuel() {
        System.out.println("Заправляем автобус дизельным топливом.");
    }
}

abstract class VehicleFactory {
    public abstract IVehicle CreateVehicle();
}

class CarFactory extends VehicleFactory {
    private String brand;
    private String model;
    private String fuelType;

    public CarFactory(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Car(brand, model, fuelType);
    }
}

class MotorcycleFactory extends VehicleFactory {
    private String type;
    private int engineCapacity;

    public MotorcycleFactory(String type, int engineCapacity) {
        this.type = type;
        this.engineCapacity = engineCapacity;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Motorcycle(type, engineCapacity);
    }
}

class TruckFactory extends VehicleFactory {
    private int capacity;
    private int axles;

    public TruckFactory(int capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Truck(capacity, axles);
    }
}

class BusFactory extends VehicleFactory {
    private int seats;
    private String route;

    public BusFactory(int seats, String route) {
        this.seats = seats;
        this.route = route;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Bus(seats, route);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите тип транспорта: car, motorcycle, truck, bus");
        String choice = scanner.nextLine();

        VehicleFactory factory = null;

        switch (choice.toLowerCase()) {
            case "car":
                System.out.print("Введите марку: ");
                String brand = scanner.nextLine();
                System.out.print("Введите модель: ");
                String model = scanner.nextLine();
                System.out.print("Введите тип топлива: ");
                String fuel = scanner.nextLine();
                factory = new CarFactory(brand, model, fuel);
                break;

            case "motorcycle":
                System.out.print("Введите тип мотоцикла (спортивный/туристический): ");
                String type = scanner.nextLine();
                System.out.print("Введите объем двигателя (cc): ");
                int cc = scanner.nextInt();
                factory = new MotorcycleFactory(type, cc);
                break;

            case "truck":
                System.out.print("Введите грузоподъемность (тонн): ");
                int capacity = scanner.nextInt();
                System.out.print("Введите количество осей: ");
                int axles = scanner.nextInt();
                factory = new TruckFactory(capacity, axles);
                break;

            case "bus":
                System.out.print("Введите количество мест: ");
                int seats = scanner.nextInt();
                scanner.nextLine(); // очистка буфера
                System.out.print("Введите маршрут: ");
                String route = scanner.nextLine();
                factory = new BusFactory(seats, route);
                break;

            default:
                System.out.println("Неизвестный тип транспорта.");
                System.exit(0);
        }

        IVehicle vehicle = factory.CreateVehicle();
        vehicle.Drive();
        vehicle.Refuel();

        scanner.close();
    }
}
