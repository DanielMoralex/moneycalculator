package software.ulpgc.moneycalculator.application.sabina;

import software.ulpgc.moneycalculator.architecture.control.ExchangeCommand;

public class Main {
    public static void main(String[] args) {
        Desktop desktop = new Desktop(new WebService.CurrencyLoader().loadAll());
        desktop.addCommand("exchange", new ExchangeCommand(
                desktop.moneyDialog(),
                desktop.currencyDialog(),
                new WebService.ExchangeCurrencyLoader(),
                desktop.moneyDisplay()
        ));
        desktop.setVisible(true);
    }
}
