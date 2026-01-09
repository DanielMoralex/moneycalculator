package software.ulpgc.moneycalculator.application.sabina;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import software.ulpgc.moneycalculator.architecture.io.CurrencyLoader;
import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.model.ExchangeRate;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class WebService {
    private static final String API_KEY = "6d021c2e7dd1b589d0d3689b";
    private static final String apiURL = "https://v6.exchangerate-api.com/v6/API-KEY/".replace("API-KEY", API_KEY);

    public static class CurrencyLoader implements software.ulpgc.moneycalculator.architecture.io.CurrencyLoader {

        @Override
        public List<Currency> loadAll() {
            try {
                return loadAllCurrencies();
            } catch (IOException e) {
                return List.of();
            }
        }

        private List<Currency> loadAllCurrencies() throws IOException {
            try (InputStream is = openInputStream(createConnection())) {
                return readCurrenciesWith(jsonIn(is));
            }
        }

        private List<Currency> readCurrenciesWith(String json) {
            return readCurrenciesWith(jsonObjectIn(json));
        }

        private List<Currency> readCurrenciesWith(JsonObject jsonObject) {
            return readCurrenciesWith(jsonObject.get("supported_codes").getAsJsonArray());
        }

        private List<Currency> readCurrenciesWith(JsonArray supportedCurrencies) {
            List<Currency> currencies = new ArrayList<>();
            for (JsonElement currency : supportedCurrencies) {
                currencies.add(readCurrencyWith(currency.getAsJsonArray()));
            }
            return currencies;
        }

        private Currency readCurrencyWith(JsonArray currency) {
            return new Currency(currency.get(0).getAsString(), currency.get(1).getAsString());
        }

        private static JsonObject jsonObjectIn(String json) {
            return new Gson().fromJson(json, JsonObject.class);
        }

        private String jsonIn(InputStream is) throws IOException {
            return new String(is.readAllBytes());
        }

        private InputStream openInputStream(URLConnection connection) throws IOException {
            return connection.getInputStream();
        }

        private static URLConnection createConnection() throws IOException {
            URL url = new URL((apiURL + "codes"));
            return url.openConnection();
        }
    }

    public static class ExchangeCurrencyLoader implements software.ulpgc.moneycalculator.architecture.io.ExchangeRateLoader {

        @Override
        public ExchangeRate load(Currency from, Currency to) {
            try {
                return new ExchangeRate(
                        LocalDate.now(),
                        from,
                        to,
                        readExchangeRate(new URL(apiURL + "pair/" + from.code() + "/" + to.code())));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        private double readExchangeRate(URL url) throws IOException {
            return readExchangeRate(url.openConnection());
        }

        private double readExchangeRate(URLConnection urlConnection) throws IOException {
            try (InputStream is = urlConnection.getInputStream()){
                return readExchangeRate(new String(new BufferedInputStream(is).readAllBytes()));
            }
        }

        private double readExchangeRate(String json) {
            JsonObject jsonObject = new Gson().fromJson(json, JsonObject.class);
            return jsonObject.get("conversion_rate").getAsDouble();
        }

    }
}
