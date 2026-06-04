package com.bank.dk.fx.eligibility.store;

import com.bank.dk.fx.eligibility.api.model.Currency;
import com.bank.dk.fx.eligibility.api.model.CurrencyPair;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class FxCurrencyPairStore {

  private final List<CurrencyPair> stored = List.of(
      new CurrencyPair(new Currency("USD"), new Currency("BTN")),
      new CurrencyPair(new Currency("EUR"), new Currency("BTN"))
  );

  public List<CurrencyPair> getStored() {

    return stored;
  }
}
