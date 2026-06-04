package com.bank.dk.fx.eligibility.store;

import com.bank.dk.fx.eligibility.api.model.Currency;
import com.bank.dk.fx.eligibility.api.model.CurrencyPair;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class FxCurrencyPairManager {

  private final List<CurrencyPair> stored = List.of(
      new CurrencyPair(new Currency("USD"), new Currency("BTN")),
      new CurrencyPair(new Currency("EUR"), new Currency("BTN"))
  );

  public CurrencyPair getCurrencyPair(String source, String destination) {

    Currency currency1 = new Currency(source);
    Currency currency2 = new Currency(destination);

    return stored.stream()
        .filter(currencyPair -> matches(currencyPair, currency1, currency2))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException(
            "\u8d27\u5e01\u5bf9\u4e0d\u5b58\u5728: " + source + "/" + destination));
  }

  private boolean matches(CurrencyPair currencyPair, Currency currency1, Currency currency2) {
    return (currencyPair.getBaseCurrency().equals(currency1)
        && currencyPair.getSecondCurrency().equals(currency2)
    ) || (currencyPair.getBaseCurrency().equals(currency2)
        && currencyPair.getSecondCurrency().equals(currency1)
    );
  }
}
