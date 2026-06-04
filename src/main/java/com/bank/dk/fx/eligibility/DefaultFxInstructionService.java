package com.bank.dk.fx.eligibility;

import com.bank.dk.fx.eligibility.api.FxInstructionService;
import com.bank.dk.fx.eligibility.api.model.Currency;
import com.bank.dk.fx.eligibility.api.model.CurrencyPair;
import com.bank.dk.fx.eligibility.api.model.Direction;
import com.bank.dk.fx.eligibility.api.model.FxInstruction;
import com.bank.dk.fx.eligibility.store.FxCurrencyPairStore;
import org.springframework.stereotype.Service;

@Service
public class DefaultFxInstructionService implements FxInstructionService {

  private FxCurrencyPairStore store;

  public DefaultFxInstructionService(FxCurrencyPairStore store) {
    this.store = store;
  }

  @Override
  public FxInstruction getInstruction(String source, String destination) {

    Currency currency1 = new Currency(source);
    Currency currency2 = new Currency(destination);

    return store.getStored().stream()
        .filter(currencyPair -> matches(currencyPair, currency1, currency2))
        .map(currencyPair -> new FxInstruction(currencyPair, direction(currencyPair, currency1)))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException(
            "Currency pair not exist: " + source + "/" + destination));
  }

  private Direction direction(CurrencyPair currencyPair, Currency source) {

    return currencyPair.getBaseCurrency().equals(source) ? Direction.SELL : Direction.BUY;
  }

  private boolean matches(CurrencyPair currencyPair, Currency currency1, Currency currency2) {

    return (currencyPair.getBaseCurrency().equals(currency1)
        && currencyPair.getSecondCurrency().equals(currency2)
    ) || (currencyPair.getBaseCurrency().equals(currency2)
        && currencyPair.getSecondCurrency().equals(currency1)
    );
  }

}
