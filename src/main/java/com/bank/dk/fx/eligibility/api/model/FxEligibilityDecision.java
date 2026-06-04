package com.bank.dk.fx.eligibility.api.model;

import lombok.Data;

@Data
public class FxEligibilityDecision {

  private Outcome outcome;
  private BankEntity bankEntity;
  private ClientSegment clientSegment;
  Regulator regulator;
  RequiredControl control;

  @Override
  public String toString() {
    return "FxEligibilityDecision{" +
        "outcome=" + outcome +
        ", bankEntity=" + bankEntity +
        ", clientSegment=" + clientSegment +
        ", regulator=" + regulator +
        ", control=" + control +
        '}';
  }
}
