package com.bank.dk.fx;

import com.bank.dk.fx.eligibility.api.model.CurrencyPair;
import com.bank.dk.fx.eligibility.store.FxCurrencyPairManager;
import org.springframework.shell.standard.ShellCommandGroup;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

@ShellComponent
@ShellCommandGroup("Fx eligibility test commands")
public class FxEligibilityTestCommands {

  private FxCurrencyPairManager currencyPairManager;

  public FxEligibilityTestCommands(FxCurrencyPairManager currencyPairManager) {
    this.currencyPairManager = currencyPairManager;
  }

  @ShellMethod(key = "trade", value = "Send a test trade command")
  public String trade(
      @ShellOption(value = "--client-id", help = "Client id") String clientId,
      @ShellOption(value = "--source-currency", help = "Source currency") String sourceCurrency,
      @ShellOption(value = "--destination-currency", help = "Destination currency") String destinationCurrency) {

    CurrencyPair currencyPair = currencyPairManager.getCurrencyPair(sourceCurrency, destinationCurrency);

    return "Trade accepted: clientId=" + clientId + ", currencyPair=" + currencyPair;
  }


}
