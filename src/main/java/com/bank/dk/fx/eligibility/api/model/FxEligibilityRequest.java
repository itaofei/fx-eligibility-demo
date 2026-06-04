package com.bank.dk.fx.eligibility.api.model;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class FxEligibilityRequest {

  private String clientId;
  private Direction direction;
  private CurrencyPair currencyPair;
  private TransactionType transactionType;
  private BigDecimal amount;

}
