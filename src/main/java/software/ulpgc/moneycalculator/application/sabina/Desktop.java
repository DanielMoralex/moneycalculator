package software.ulpgc.moneycalculator.application.sabina;

import software.ulpgc.moneycalculator.architecture.control.Command;
import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.model.Money;
import software.ulpgc.moneycalculator.architecture.ui.CurrencyDialog;
import software.ulpgc.moneycalculator.architecture.ui.MoneyDialog;
import software.ulpgc.moneycalculator.architecture.ui.MoneyDisplay;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Desktop extends JFrame {
    private final Map<String, Command> commands;
    private final List<Currency> currencies;
    private JComboBox<Currency> outputCurrency;
    private JTextField outputAmount;
    private JComboBox<Currency> inputCurrency;
    private JTextField inputAmount;

    public Desktop(List<Currency> currencies) {
        this.commands = new HashMap<>();
        this.currencies = currencies;
        this.setTitle("Money Calculator");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 250);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.getContentPane().add(mainpanel());
    }

    private JPanel mainpanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);

        panel.add(inputPanel(), BorderLayout.NORTH);
        panel.add(outputPanel(), BorderLayout.CENTER);
        panel.add(calculateButton(), BorderLayout.SOUTH);

        return panel;
    }

    private JPanel inputPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBackground(Color.WHITE);

        panel.add(new JLabel("Cantidad:"));
        panel.add(inputAmount = new JTextField());

        panel.add(new JLabel("Moneda origen:"));
        panel.add(inputCurrency = currencySelector());

        return panel;
    }

    private JPanel outputPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBackground(Color.WHITE);

        panel.add(new JLabel("Resultado:"));
        panel.add(outputAmount = amountOutput());

        panel.add(new JLabel("Moneda destino:"));
        panel.add(outputCurrency = currencySelector());

        return panel;
    }

    private JTextField amountOutput() {
        JTextField textField = new JTextField();
        textField.setEditable(false);
        return textField;
    }

    private JComboBox<Currency> currencySelector() {
        return new JComboBox<>(currencies.toArray(new Currency[0]));
    }

    private Component calculateButton() {
        JButton button = new JButton("Calcular");
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(0, 120, 215));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);

        button.addActionListener(e -> commands.get("exchange").execute());
        return button;
    }

    public void addCommand(String name, Command command) {
        commands.put(name, command);
    }

    public MoneyDialog moneyDialog() {
        return () -> new Money(inputAmount(), inputCurrency());
    }

    public CurrencyDialog currencyDialog() {
        return this::outputCurrency;
    }

    public MoneyDisplay moneyDisplay() {
        return money -> outputAmount.setText(money.amount() + "");
    }

    private double inputAmount() {
        return Double.parseDouble(inputAmount.getText());
    }

    private Currency inputCurrency() {
        return (Currency) inputCurrency.getSelectedItem();
    }

    private Currency outputCurrency() {
        return (Currency) outputCurrency.getSelectedItem();
    }

}
