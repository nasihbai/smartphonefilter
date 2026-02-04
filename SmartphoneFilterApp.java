import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SmartphoneFilterApp extends JFrame {
    private JTextPane chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JTable resultsTable;
    private DefaultTableModel tableModel;
    private ConversationManager conversation;
    private StyledDocument chatDoc;

    // Styles for chat messages
    private Style botStyle;
    private Style userStyle;
    private Style systemStyle;

    public SmartphoneFilterApp() {
        setTitle("Smartphone Filter Assistant");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 700);
        setLocationRelativeTo(null);

        conversation = new ConversationManager();
        initializeComponents();
        initializeStyles();
        layoutComponents();
        setupEventListeners();

        // Start the conversation
        SwingUtilities.invokeLater(() -> {
            appendBotMessage(conversation.getWelcomeMessage());
            appendBotMessage(conversation.getCurrentQuestion());
        });
    }

    private void initializeComponents() {
        // Chat area
        chatArea = new JTextPane();
        chatArea.setEditable(false);
        chatArea.setBackground(new Color(245, 245, 245));
        chatDoc = chatArea.getStyledDocument();

        // Input field
        inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Send button
        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        sendButton.setBackground(new Color(0, 120, 215));
        sendButton.setForeground(Color.BLACK);
        sendButton.setFocusPainted(false);

        // Results table
        String[] columns = {"Brand", "Model", "Year", "Price (RM)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        resultsTable = new JTable(tableModel);
        resultsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        resultsTable.setRowHeight(25);

        // Custom header renderer to ensure colors work on Windows
        resultsTable.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setBackground(new Color(0, 120, 215));
                label.setForeground(Color.BLACK);
                label.setFont(new Font("Segoe UI", Font.BOLD, 12));
                label.setHorizontalAlignment(JLabel.CENTER);
                label.setOpaque(true);
                return label;
            }
        });
    }

    private void initializeStyles() {
        // Bot message style (blue)
        botStyle = chatArea.addStyle("BotStyle", null);
        StyleConstants.setForeground(botStyle, new Color(0, 100, 180));
        StyleConstants.setFontFamily(botStyle, "Segoe UI");
        StyleConstants.setFontSize(botStyle, 14);
        StyleConstants.setBold(botStyle, true);

        // User message style (dark gray)
        userStyle = chatArea.addStyle("UserStyle", null);
        StyleConstants.setForeground(userStyle, new Color(50, 50, 50));
        StyleConstants.setFontFamily(userStyle, "Segoe UI");
        StyleConstants.setFontSize(userStyle, 14);

        // System message style (green)
        systemStyle = chatArea.addStyle("SystemStyle", null);
        StyleConstants.setForeground(systemStyle, new Color(0, 128, 0));
        StyleConstants.setFontFamily(systemStyle, "Segoe UI");
        StyleConstants.setFontSize(systemStyle, 13);
        StyleConstants.setItalic(systemStyle, true);
    }

    private void layoutComponents() {
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Chat panel (top)
        JPanel chatPanel = new JPanel(new BorderLayout());
        chatPanel.setBorder(BorderFactory.createTitledBorder("Chat"));
        JScrollPane chatScroll = new JScrollPane(chatArea);
        chatScroll.setPreferredSize(new Dimension(680, 300));
        chatPanel.add(chatScroll, BorderLayout.CENTER);

        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout(5, 0));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        chatPanel.add(inputPanel, BorderLayout.SOUTH);

        // Results panel (bottom)
        JPanel resultsPanel = new JPanel(new BorderLayout());
        resultsPanel.setBorder(BorderFactory.createTitledBorder("Results"));
        JScrollPane tableScroll = new JScrollPane(resultsTable);
        tableScroll.setPreferredSize(new Dimension(680, 250));
        resultsPanel.add(tableScroll, BorderLayout.CENTER);

        // Main layout
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, chatPanel, resultsPanel);
        splitPane.setResizeWeight(0.5);
        splitPane.setDividerLocation(400);
        add(splitPane, BorderLayout.CENTER);
    }

    private void setupEventListeners() {
        // Send button click
        sendButton.addActionListener(e -> processUserInput());

        // Enter key in input field
        inputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    processUserInput();
                }
            }
        });
    }

    private void processUserInput() {
        String userInput = inputField.getText().trim();
        if (userInput.isEmpty()) {
            return;
        }

        // Display user message
        appendUserMessage(userInput);
        inputField.setText("");

        // Process input and get response
        String response = conversation.processInput(userInput);

        if (response != null && !response.isEmpty()) {
            appendBotMessage(response);
        }

        // Check if we should show results
        if (conversation.shouldShowResults()) {
            updateResultsTable(conversation.getFilteredResults());
            appendSystemMessage("Results displayed in table below. " +
                conversation.getFilteredResults().size() + " smartphone(s) found.");

            // Ask if user wants to search again
            appendBotMessage(conversation.getRestartPrompt());
        }

        // Get next question if available
        String nextQuestion = conversation.getCurrentQuestion();
        if (nextQuestion != null && !nextQuestion.isEmpty() && !conversation.shouldShowResults()) {
            appendBotMessage(nextQuestion);
        }
    }

    private void appendBotMessage(String message) {
        try {
            chatDoc.insertString(chatDoc.getLength(), "Bot: " + message + "\n\n", botStyle);
            scrollToBottom();
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }

    private void appendUserMessage(String message) {
        try {
            chatDoc.insertString(chatDoc.getLength(), "You: " + message + "\n\n", userStyle);
            scrollToBottom();
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }

    private void appendSystemMessage(String message) {
        try {
            chatDoc.insertString(chatDoc.getLength(), ">> " + message + "\n\n", systemStyle);
            scrollToBottom();
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }

    private void scrollToBottom() {
        chatArea.setCaretPosition(chatDoc.getLength());
    }

    private void updateResultsTable(List<Smartphone> results) {
        // Clear existing rows
        tableModel.setRowCount(0);

        // Add new rows
        for (Smartphone phone : results) {
            tableModel.addRow(new Object[]{
                phone.getBrand(),
                phone.getDevice(),
                phone.getYear(),
                String.format("%.2f", phone.getPrice())
            });
        }
    }

    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Launch application
        SwingUtilities.invokeLater(() -> {
            SmartphoneFilterApp app = new SmartphoneFilterApp();
            app.setVisible(true);
        });
    }
}

// Smartphone data class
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

    public String getBrand() { return brand; }
    public String getDevice() { return device; }
    public String getYear() { return year; }
    public double getPrice() { return price; }
}

// Conversation state machine
class ConversationManager {
    private enum State {
        ASK_SHOW_ALL,
        ASK_FILTER_BRAND,
        GET_BRAND,
        ASK_FILTER_YEAR,
        GET_YEAR_MIN,
        GET_YEAR_MAX,
        ASK_FILTER_PRICE,
        GET_PRICE_MIN,
        GET_PRICE_MAX,
        SHOW_RESULTS,
        ASK_RESTART
    }

    private State currentState;
    private boolean filterByBrand, filterByYear, filterByPrice;
    private String selectedBrand;
    private int yearMin, yearMax;
    private double priceMin, priceMax;
    private boolean resultsReady;
    private List<Smartphone> smartphones;
    private List<String> brands;

    public ConversationManager() {
        initializeData();
        reset();
    }

    private void initializeData() {
        smartphones = Arrays.asList(
            new Smartphone("Apple", "iPhone 17", "2025", 4000),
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

        brands = smartphones.stream()
            .map(s -> s.getBrand().toLowerCase())
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }

    private void reset() {
        currentState = State.ASK_SHOW_ALL;
        filterByBrand = false;
        filterByYear = false;
        filterByPrice = false;
        selectedBrand = null;
        yearMin = 0;
        yearMax = 0;
        priceMin = 0;
        priceMax = 0;
        resultsReady = false;
    }

    public String getWelcomeMessage() {
        return "Welcome to the Smartphone Filter Assistant! I'll help you find the perfect smartphone.";
    }

    public String getCurrentQuestion() {
        switch (currentState) {
            case ASK_SHOW_ALL:
                return "Would you like to see all available smartphones first? (Y/N)";
            case ASK_FILTER_BRAND:
                return "Would you like to filter by brand? (Y/N)";
            case GET_BRAND:
                return "Please choose a brand from: " + String.join(", ", brands);
            case ASK_FILTER_YEAR:
                return "Would you like to filter by year? (Y/N)";
            case GET_YEAR_MIN:
                return "Enter the minimum year (2020-2026):";
            case GET_YEAR_MAX:
                return "Enter the maximum year (2020-2026):";
            case ASK_FILTER_PRICE:
                return "Would you like to filter by price? (Y/N)";
            case GET_PRICE_MIN:
                return "Enter the minimum price (RM):";
            case GET_PRICE_MAX:
                return "Enter the maximum price (RM):";
            case ASK_RESTART:
                return "";
            default:
                return "";
        }
    }

    public String processInput(String input) {
        input = input.trim();

        switch (currentState) {
            case ASK_SHOW_ALL:
                if (input.equalsIgnoreCase("Y")) {
                    currentState = State.ASK_FILTER_BRAND;
                    // Show all phones in results
                    resultsReady = true;
                    filterByBrand = false;
                    filterByYear = false;
                    filterByPrice = false;
                    return "Showing all " + smartphones.size() + " smartphones in the table.";
                } else if (input.equalsIgnoreCase("N")) {
                    currentState = State.ASK_FILTER_BRAND;
                    return "Alright, let's set up your filters.";
                } else {
                    return "Please enter Y for Yes or N for No.";
                }

            case ASK_FILTER_BRAND:
                resultsReady = false;
                if (input.equalsIgnoreCase("Y")) {
                    filterByBrand = true;
                    currentState = State.GET_BRAND;
                    return "";
                } else if (input.equalsIgnoreCase("N")) {
                    filterByBrand = false;
                    currentState = State.ASK_FILTER_YEAR;
                    return "";
                } else {
                    return "Please enter Y for Yes or N for No.";
                }

            case GET_BRAND:
                if (brands.contains(input.toLowerCase())) {
                    selectedBrand = input.toLowerCase();
                    currentState = State.ASK_FILTER_YEAR;
                    return "Brand filter set to: " + input;
                } else {
                    return "Invalid brand. Please choose from: " + String.join(", ", brands);
                }

            case ASK_FILTER_YEAR:
                if (input.equalsIgnoreCase("Y")) {
                    filterByYear = true;
                    currentState = State.GET_YEAR_MIN;
                    return "";
                } else if (input.equalsIgnoreCase("N")) {
                    filterByYear = false;
                    currentState = State.ASK_FILTER_PRICE;
                    return "";
                } else {
                    return "Please enter Y for Yes or N for No.";
                }

            case GET_YEAR_MIN:
                try {
                    int year = Integer.parseInt(input);
                    if (year >= 2020 && year <= 2026) {
                        yearMin = year;
                        currentState = State.GET_YEAR_MAX;
                        return "Minimum year set to: " + year;
                    } else {
                        return "Please enter a year between 2020 and 2026.";
                    }
                } catch (NumberFormatException e) {
                    return "Please enter a valid number.";
                }

            case GET_YEAR_MAX:
                try {
                    int year = Integer.parseInt(input);
                    if (year >= 2020 && year <= 2026) {
                        if (year >= yearMin) {
                            yearMax = year;
                            currentState = State.ASK_FILTER_PRICE;
                            return "Maximum year set to: " + year;
                        } else {
                            return "Maximum year must be greater than or equal to minimum year (" + yearMin + ").";
                        }
                    } else {
                        return "Please enter a year between 2020 and 2026.";
                    }
                } catch (NumberFormatException e) {
                    return "Please enter a valid number.";
                }

            case ASK_FILTER_PRICE:
                if (input.equalsIgnoreCase("Y")) {
                    filterByPrice = true;
                    currentState = State.GET_PRICE_MIN;
                    return "";
                } else if (input.equalsIgnoreCase("N")) {
                    filterByPrice = false;
                    currentState = State.SHOW_RESULTS;
                    resultsReady = true;
                    return "Applying your filters...";
                } else {
                    return "Please enter Y for Yes or N for No.";
                }

            case GET_PRICE_MIN:
                try {
                    double price = Double.parseDouble(input);
                    if (price >= 0) {
                        priceMin = price;
                        currentState = State.GET_PRICE_MAX;
                        return "Minimum price set to: RM" + String.format("%.2f", price);
                    } else {
                        return "Please enter a positive number.";
                    }
                } catch (NumberFormatException e) {
                    return "Please enter a valid number.";
                }

            case GET_PRICE_MAX:
                try {
                    double price = Double.parseDouble(input);
                    if (price >= priceMin) {
                        priceMax = price;
                        currentState = State.SHOW_RESULTS;
                        resultsReady = true;
                        return "Maximum price set to: RM" + String.format("%.2f", price) + "\nApplying your filters...";
                    } else {
                        return "Maximum price must be greater than or equal to minimum price (RM" +
                            String.format("%.2f", priceMin) + ").";
                    }
                } catch (NumberFormatException e) {
                    return "Please enter a valid number.";
                }

            case SHOW_RESULTS:
            case ASK_RESTART:
                if (input.equalsIgnoreCase("Y")) {
                    reset();
                    return "Let's start a new search!";
                } else if (input.equalsIgnoreCase("N")) {
                    return "Thank you for using Smartphone Filter Assistant! You can close the application or type Y to search again.";
                } else {
                    return "Please enter Y for Yes or N for No.";
                }

            default:
                return "Something went wrong. Please restart the application.";
        }
    }

    public boolean shouldShowResults() {
        return resultsReady;
    }

    public String getRestartPrompt() {
        currentState = State.ASK_RESTART;
        return "Would you like to search again? (Y/N)";
    }

    public List<Smartphone> getFilteredResults() {
        return smartphones.stream()
            .filter(s -> !filterByBrand || s.getBrand().equalsIgnoreCase(selectedBrand))
            .filter(s -> !filterByYear || (Integer.parseInt(s.getYear()) >= yearMin && Integer.parseInt(s.getYear()) <= yearMax))
            .filter(s -> !filterByPrice || (s.getPrice() >= priceMin && s.getPrice() <= priceMax))
            .collect(Collectors.toList());
    }
}
