package com.bank.dk.fx.eligibility.api.model;

import lombok.Data;

@Data
public class CurrencyPair {

  private Currency baseCurrency;
  private Currency secondCurrency;

  public CurrencyPair(Currency baseCurrency, Currency secondCurrency) {
    this.baseCurrency = baseCurrency;
    this.secondCurrency = secondCurrency;
  }

  @Override
  public String toString() {
    return baseCurrency.getCode() + "/" + secondCurrency.getCode();
  }
}
