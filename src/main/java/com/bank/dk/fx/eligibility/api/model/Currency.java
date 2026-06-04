package com.bank.dk.fx.eligibility.api.model;

import lombok.Data;

@Data
public class Currency {

  private String code;

  public Currency(String code) {
    this.code = code;
  }
}
