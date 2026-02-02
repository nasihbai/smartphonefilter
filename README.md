# Smartphone Filter System

A Java console application that allows users to filter and search through a collection of smartphones based on multiple criteria such as brand, year, and price.

## Features

- **Display All Devices**: View all available smartphones in a formatted table
- **Brand Filtering**: Filter smartphones by manufacturer (Apple, Samsung, Google, OnePlus, Xiaomi)
- **Year Range Filtering**: Filter devices released within a specific year range (2020-2026)
- **Price Range Filtering**: Filter smartphones based on price range (in RM - Malaysian Ringgit)
- **Combined Filters**: Apply multiple filters simultaneously for refined search results
- **Java Streams API**: Utilizes modern Java features for efficient data processing

## Project Structure

```
smartphonefilter/
├── Main.java           # Main application class with filtering logic
├── Smartphone.class    # Compiled Smartphone class
├── Main.class          # Compiled Main class
└── README.md          # Project documentation
```

## Classes

### Smartphone Class
Data model representing a smartphone with the following properties:
- `brand` (String): Manufacturer name
- `device` (String): Device model name
- `year` (String): Release year
- `price` (double): Price in Malaysian Ringgit (RM)

**Location**: [Main.java:4-36](Main.java#L4-L36)

### Main Class
Contains the application logic and filtering system.

**Key Methods**:
- `printSmartphones(List<Smartphone> list)`: Displays smartphones in a formatted table - [Main.java:40-50](Main.java#L40-L50)
- `main(String[] args)`: Entry point with user interaction and filtering logic - [Main.java:52-178](Main.java#L52-L178)

## Requirements

- Java Development Kit (JDK) 11 or higher
- Command line terminal or IDE with Java support

## Compilation

Compile the Java source file using:

```bash
javac Main.java
```

This will generate `Main.class` and `Smartphone.class` files.

## Running the Application

Execute the compiled program:

```bash
java Main
```

## Usage

1. **Initial Display**: The application will ask if you want to see all devices
   ```
   Show all devices? (Y/N):
   ```

2. **Brand Filter**: Choose whether to filter by brand
   ```
   Filter by brand? (Y/N):
   ```
   - If yes, select from available brands: apple, google, oneplus, samsung, xiaomi

3. **Year Filter**: Choose whether to filter by year range
   ```
   Filter by year? (Y/N):
   ```
   - If yes, enter two years between 2020 and 2026

4. **Price Filter**: Choose whether to filter by price range
   ```
   Filter by price? (Y/N):
   ```
   - If yes, enter minimum and maximum price in RM

5. **View Results**: The application displays all smartphones matching your criteria

## Example Usage

```
Smartphone Filter System
Show all devices? (Y/N):
Y
Brand      | Model           | Year   | Price
-----------------------------------------------
Apple      | iPhone 17       | 2025   | RM4000.00
Apple      | iPhone 12       | 2020   | RM2815.00
...

Choose filters
Filter by brand? (Y/N):
Y
Choose from list of brands:
apple
google
oneplus
samsung
xiaomi
apple

Filter by year? (Y/N):
Y
Enter year range from 2020 to 2026
Range 1:
2023
Range 2:
2025

Filter by price? (Y/N):
Y
Enter price range:
Minimum RM:
3000
Maximum RM:
4000

Brand: Apple,
Device: iPhone 15,
Year: 2023,
Price: RM3349.0
...
```

## Sample Data

The application includes 28 pre-loaded smartphones:
- **Apple**: iPhone 12-18 (2020-2026)
- **Samsung**: Galaxy S20-S26 (2020-2026)
- **Google**: Pixel 5-11 (2020-2026)
- **OnePlus**: 8 Pro, 10 Pro, 12, 13 Pro (2020-2026)
- **Xiaomi**: Mi 11, 13 Pro, 14 Ultra (2021-2025)

Price range: RM2815 - RM5500

## Technical Implementation

- **Java Streams**: Uses functional programming with `stream()`, `filter()`, `map()`, and `distinct()` for data manipulation
- **Immutable Collections**: Uses `List.of()` for creating immutable lists
- **String Formatting**: Utilizes `printf()` for aligned table output
- **User Input**: Scanner class for interactive console input

## Future Enhancements

Potential improvements could include:
- External data source (JSON/CSV/Database)
- Additional filter criteria (RAM, storage, screen size)
- Sorting options (by price, year, brand)
- Export filtered results
- GUI interface
- Data persistence

## License

This is an educational project for learning Java programming concepts.
