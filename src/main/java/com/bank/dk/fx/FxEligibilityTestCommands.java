package com.bank.dk.fx;

import com.bank.dk.fx.eligibility.api.FxEligibilityService;
import com.bank.dk.fx.eligibility.api.FxInstructionService;
import com.bank.dk.fx.eligibility.api.model.FxEligibilityDecision;
import com.bank.dk.fx.eligibility.api.model.FxEligibilityRequest;
import com.bank.dk.fx.eligibility.api.model.FxInstruction;
import com.bank.dk.fx.eligibility.api.model.TransactionType;
import org.springframework.shell.standard.ShellCommandGroup;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

@ShellComponent
@ShellCommandGroup("Fx eligibility test commands")
public class FxEligibilityTestCommands {

  private FxInstructionService instructionService;

  private FxEligibilityService eligibilityService;

  public FxEligibilityTestCommands(FxInstructionService instructionService,
      FxEligibilityService eligibilityService) {
    this.instructionService = instructionService;
    this.eligibilityService = eligibilityService;
  }

  @ShellMethod(key = "trade", value = "Send a test trade command")
  public FxEligibilityDecision trade(
      @ShellOption(value = "--cid", help = "Client id") String cid,
      @ShellOption(value = "--tt", help = "Transaction type") String tt,
      @ShellOption(value = "--src", help = "Source currency") String src,
      @ShellOption(value = "--dst", help = "Destination currency") String dst) {

    FxInstruction instruction = instructionService.getInstruction(src, dst);

    FxEligibilityRequest req = new FxEligibilityRequest();
    req.setClientId(cid);
    req.setTransactionType(TransactionType.valueOf(tt.toUpperCase()));
    req.setCurrencyPair(instruction.currencyPair());
    req.setDirection(instruction.direction());

    FxEligibilityDecision decision = eligibilityService.evaludate(req);

    return decision;
  }

}
