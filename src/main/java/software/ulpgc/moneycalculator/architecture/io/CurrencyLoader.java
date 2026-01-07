package software.ulpgc.moneycalculator.architecture.io;

import software.ulpgc.moneycalculator.architecture.model.Currency;

import java.awt.*;

public interface CurrencyLoader {
    List<Currency> loadAll();
}
