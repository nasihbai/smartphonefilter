# Smartphone Filter System

A Java application that allows users to filter and search through a collection of smartphones based on multiple criteria such as brand, year, and price. Available in both **Console** and **GUI** versions.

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
├── Main.java                  # Console application
├── SmartphoneFilterApp.java   # GUI application (Java Swing)
├── README.md                  # Project documentation
└── *.class                    # Compiled class files
```

## Requirements

- Java Development Kit (JDK) 8 or higher
- Command line terminal or IDE with Java support

## Quick Start

### Option 1: GUI Application (Recommended)

The GUI application provides a chat-bot style interface with a results table.

**Compile:**
```bash
javac SmartphoneFilterApp.java
```

**Run:**
```bash
java SmartphoneFilterApp
```

**If Java is not in your PATH (Windows example):**
```powershell
& "C:\path\to\jdk\bin\javac.exe" SmartphoneFilterApp.java
& "C:\path\to\jdk\bin\java.exe" SmartphoneFilterApp
```

### Option 2: Console Application

The original command-line version.

**Compile:**
```bash
javac Main.java
```

**Run:**
```bash
java Main
```

## GUI Application Guide

The GUI application features:
- **Chat Panel**: Interactive conversation with the filter assistant
- **Input Field**: Type your responses (Y/N, brand names, numbers)
- **Send Button**: Submit your input (or press Enter)
- **Results Table**: Displays filtered smartphones with Brand, Model, Year, and Price

### Conversation Flow

1. **Welcome**: The assistant greets you
2. **Show All?** (Y/N): Display all 29 smartphones in the table
3. **Filter by Brand?** (Y/N): If yes, choose from: apple, google, oneplus, samsung, xiaomi
4. **Filter by Year?** (Y/N): If yes, enter minimum and maximum year (2020-2026)
5. **Filter by Price?** (Y/N): If yes, enter minimum and maximum price in RM
6. **Results**: Filtered phones appear in the table
7. **Search Again?** (Y/N): Start a new search or exit

## Console Application Guide

1. **Initial Display**: Choose to see all devices
   ```
   Show all devices? (Y/N):
   ```

2. **Brand Filter**: Select from available brands
   ```
   Filter by brand? (Y/N):
   ```

3. **Year Filter**: Enter year range (2020-2026)
   ```
   Filter by year? (Y/N):
   ```

4. **Price Filter**: Enter price range in RM
   ```
   Filter by price? (Y/N):
   ```

5. **View Results**: Matching smartphones are displayed

## Sample Data

The application includes 29 pre-loaded smartphones:

| Brand    | Models                        | Years     |
|----------|-------------------------------|-----------|
| Apple    | iPhone 12-18                  | 2020-2026 |
| Samsung  | Galaxy S20-S26                | 2020-2026 |
| Google   | Pixel 5-11                    | 2020-2026 |
| OnePlus  | 8 Pro, 10 Pro, 12, 13 Pro     | 2020-2026 |
| Xiaomi   | Mi 11, 13 Pro, 14 Ultra       | 2021-2025 |

**Price Range**: RM2,815 - RM5,500

## Classes

### Smartphone Class
Data model with properties:
- `brand` (String): Manufacturer name
- `device` (String): Device model name
- `year` (String): Release year
- `price` (double): Price in Malaysian Ringgit (RM)

### SmartphoneFilterApp Class (GUI)
Java Swing application with:
- JTextPane for chat messages
- JTextField for user input
- JTable for results display
- ConversationManager for state machine logic

### Main Class (Console)
Command-line application with Scanner-based input.

## Technical Implementation

- **Java Streams**: Functional filtering with `stream()`, `filter()`, `map()`, `distinct()`
- **Java Swing**: GUI components for the desktop application
- **State Machine**: ConversationManager handles guided conversation flow
- **Custom Renderers**: Table header styling for Windows compatibility

## License

This is an educational project for learning Java programming concepts.
