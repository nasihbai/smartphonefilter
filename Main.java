import java.util.List;
import java.util.Scanner;

class Smartphone {
    private String brand;
    private String device;
    private String year;
    private double price;

    public Smartphone(String brand, String device, String year, double price) {
        this.brand = brand;
        this.device = device;
        this.year = year;
        this.price = price;
    }

    // Getters
    public String getBrand() {
        return brand;
    }
    public String getDevice() {
        return device;
    }
    public String getYear() {
        return year;
    }
    public double getPrice() {
        return price;
    }

    // Override toString
    @Override
    public String toString() {
        return "\nBrand: " + brand + ",\nDevice: " + device + ",\nYear: " + year + ",\nPrice: RM" + price + "\n";
    }
}


public class Main {
    public static void printSmartphones(List<Smartphone> list) {
        // Print header
        System.out.printf("%-10s | %-15s | %-6s | %-7s%n", "Brand", "Model", "Year", "Price");
        System.out.println("-----------------------------------------------");

        // Print each smartphone
        for (Smartphone s : list) {
            System.out.printf("%-10s | %-15s | %-6s | RM%-6.2f%n",
                    s.getBrand(), s.getDevice(), s.getYear(), s.getPrice());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Example smartphone list
        List<Smartphone> smartphones = List.of(
                new Smartphone("Apple","iPhone 17", "2025", 4000),
                new Smartphone("Apple", "iPhone 12", "2020", 2815),
                new Smartphone("Samsung", "Galaxy S20", "2020", 4000),
                new Smartphone("Google", "Pixel 5", "2020", 4080),
                new Smartphone("OnePlus", "8 Pro", "2020", 4510),

                new Smartphone("Apple", "iPhone 13", "2021", 3227),
                new Smartphone("Samsung", "Galaxy S21", "2021", 4000),
                new Smartphone("Google", "Pixel 6", "2021", 4614),
                new Smartphone("Xiaomi", "Mi 11", "2021", 4600),

                new Smartphone("Apple", "iPhone 14", "2022", 3279),
                new Smartphone("Samsung", "Galaxy S22", "2022", 3700),
                new Smartphone("Google", "Pixel 7", "2022", 4355),
                new Smartphone("OnePlus", "10 Pro", "2022", 5000),

                new Smartphone("Apple", "iPhone 15", "2023", 3349),
                new Smartphone("Samsung", "Galaxy S23", "2023", 3900),
                new Smartphone("Google", "Pixel 8", "2023", 4575),
                new Smartphone("Xiaomi", "13 Pro", "2023", 4820),

                new Smartphone("Apple", "iPhone 16", "2024", 3500),
                new Smartphone("Samsung", "Galaxy S24", "2024", 4000),
                new Smartphone("Google", "Pixel 9", "2024", 4700),
                new Smartphone("OnePlus", "12", "2024", 5400),

                new Smartphone("Apple", "iPhone 17", "2025", 4000),
                new Smartphone("Samsung", "Galaxy S25", "2025", 4200),
                new Smartphone("Google", "Pixel 10", "2025", 4800),
                new Smartphone("Xiaomi", "14 Ultra", "2025", 5000),

                new Smartphone("Apple", "iPhone 18", "2026", 4200),
                new Smartphone("Samsung", "Galaxy S26", "2026", 4300),
                new Smartphone("Google", "Pixel 11", "2026", 4900),
                new Smartphone("OnePlus", "13 Pro", "2026", 5500)

        );

        // Put brand onto a list
        List<String> brands = smartphones.stream()
                .map(s -> s.getBrand().toLowerCase())
                .distinct()
                .sorted()
                .toList();


        System.out.println("Smartphone Filter System");
        boolean showDevice = true;  // start loop

        while (showDevice) {
            System.out.println("Show all devices? (Y/N): ");
            String printDevice = input.nextLine();

            if (printDevice.equalsIgnoreCase("Y")) {
                printSmartphones(smartphones);
                showDevice = false;
            } else {
                showDevice = false;
            }
        }

        // Choosing filters
        System.out.println("\nChoose filters");
        System.out.println("Filter by brand? (Y/N): ");
        boolean filterBrand = input.nextLine().equalsIgnoreCase("Y");
        String brand;
        if (filterBrand) {
            System.out.println("Choose from list of brands:\n" + String.join("\n", brands));
            brand = input.nextLine().toLowerCase();
            if (!brands.contains(brand)) {
                System.out.println("Brand is not in the list.");
                return;
            }
        } else {
            brand = null;
        }

        System.out.println("Filter by year? (Y/N): ");
        boolean filterYear = input.nextLine().equalsIgnoreCase("Y");
        int r1, r2;
        if (filterYear) {
            System.out.println("Enter year range from 2020 to 2026\nRange 1: ");
            r1 = input.nextInt();
            System.out.println("Range 2: ");
            r2 = input.nextInt();
            input.nextLine();
        } else {
            r2 = 0;
            r1 = 0;
        }

        System.out.println("Filter by price? (Y/N): ");
        boolean filterPrice = input.nextLine().equalsIgnoreCase("Y");
        double min, max;
        if (filterPrice) {
            System.out.println("Enter price range:\nMinimum RM: ");
            min = input.nextDouble();
            System.out.println("Maximum RM: ");
            max = input.nextDouble();
        } else {
            min = 0;
            max = 0;
        }

        // Apply all filters together
        List<Smartphone> filtered = smartphones.stream()
                .filter(s -> !filterBrand || s.getBrand().equalsIgnoreCase(brand))
                .filter(s -> !filterYear || (Integer.parseInt(s.getYear()) >= r1 && Integer.parseInt(s.getYear()) <= r2))
                .filter(s -> !filterPrice || (s.getPrice() >= min && s.getPrice() <= max))
                .toList();

        // Print results
        if (!filtered.isEmpty()) {
            filtered.forEach(System.out::println);
        } else {
            System.out.println("No smartphones found matching your criteria.");
        }

        input.close();
    }

}