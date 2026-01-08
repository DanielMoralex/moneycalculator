package software.ulpgc.moneycalculator.application.mock;

import software.ulpgc.moneycalculator.architecture.control.Command;
import software.ulpgc.moneycalculator.architecture.control.ExchangeCommand;
import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.model.Money;
import software.ulpgc.moneycalculator.architecture.ui.CurrencyDialog;
import software.ulpgc.moneycalculator.architecture.ui.MoneyDialog;
import software.ulpgc.moneycalculator.architecture.ui.MoneyDisplay;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Currency> currencies = new MockCurrencyLoader().loadAll();
        Command command = new ExchangeCommand(
                moneyDialog(currencies),
                currencyDialog(currencies),
                new MockExchangeMoneyRate(),
                moneyDisplay()
        );
        command.execute();
    }

    private static MoneyDisplay moneyDisplay() {
        return (exchange) -> System.out.println(exchange)
                ;
    }

    private static CurrencyDialog currencyDialog(List<Currency> currencies) {
        return () -> currencies.get(1);
    }

    private static MoneyDialog moneyDialog(List<Currency> currencies) {
        return () -> new Money(50, currencies.get(0));
    }
}
