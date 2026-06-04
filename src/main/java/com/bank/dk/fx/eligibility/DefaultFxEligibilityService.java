package com.bank.dk.fx.eligibility;

import com.bank.dk.fx.eligibility.api.FxEligibilityService;
import com.bank.dk.fx.eligibility.api.model.BankEntity;
import com.bank.dk.fx.eligibility.api.model.ClientSegment;
import com.bank.dk.fx.eligibility.api.model.CurrencyPair;
import com.bank.dk.fx.eligibility.api.model.Direction;
import com.bank.dk.fx.eligibility.api.model.FxEligibilityDecision;
import com.bank.dk.fx.eligibility.api.model.FxEligibilityRequest;
import com.bank.dk.fx.eligibility.api.model.Outcome;
import com.bank.dk.fx.eligibility.api.model.Regulator;
import com.bank.dk.fx.eligibility.api.model.RequiredControl;
import com.bank.dk.fx.eligibility.api.model.TransactionType;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DefaultFxEligibilityService implements FxEligibilityService {

  private static final List<Rule> RULES = List.of(
      rule(BankEntity.BHUTAN, ClientSegment.CORPORATE, null,
          TransactionType.OWN, CurrencyFlow.BTN_TO_FCY, Outcome.DENY, null),
      rule(BankEntity.BHUTAN, ClientSegment.CORPORATE, null,
          TransactionType.OWN, CurrencyFlow.FCY_TO_BTN, Outcome.ALLOW, null),
      rule(BankEntity.BHUTAN, ClientSegment.CORPORATE, null,
          TransactionType.OWN, CurrencyFlow.FCY_TO_FCY, Outcome.DENY, null),
      rule(BankEntity.BHUTAN, ClientSegment.CORPORATE, null,
          TransactionType.OUTGOING, CurrencyFlow.BTN_TO_FCY, Outcome.ALLOW,
          RequiredControl.BTFN_APPROVAL),
      rule(BankEntity.BHUTAN, ClientSegment.CORPORATE, null,
          TransactionType.OUTGOING, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),
      rule(BankEntity.BHUTAN, ClientSegment.CORPORATE, null,
          TransactionType.INCOMING, CurrencyFlow.FCY_TO_BTN, Outcome.ALLOW, null),
      rule(BankEntity.BHUTAN, ClientSegment.CORPORATE, null,
          TransactionType.INCOMING, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),

      rule(BankEntity.GMC, ClientSegment.CORPORATE, true,
          TransactionType.OWN, CurrencyFlow.BTN_TO_FCY, Outcome.DENY, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, true,
          TransactionType.OWN, CurrencyFlow.FCY_TO_BTN, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, true,
          TransactionType.OWN, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, true,
          TransactionType.OUTGOING, CurrencyFlow.BTN_TO_FCY, Outcome.ALLOW,
          RequiredControl.POST_REPORTING),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, true,
          TransactionType.OUTGOING, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, true,
          TransactionType.INCOMING, CurrencyFlow.FCY_TO_BTN, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, true,
          TransactionType.INCOMING, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),

      rule(BankEntity.GMC, ClientSegment.CORPORATE, false,
          TransactionType.OWN, CurrencyFlow.BTN_TO_FCY, Outcome.DENY, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, false,
          TransactionType.OWN, CurrencyFlow.FCY_TO_BTN, Outcome.DENY, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, false,
          TransactionType.OWN, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, false,
          TransactionType.OUTGOING, CurrencyFlow.BTN_TO_FCY, Outcome.DENY, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, false,
          TransactionType.OUTGOING, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, false,
          TransactionType.INCOMING, CurrencyFlow.FCY_TO_BTN, Outcome.DENY, null),
      rule(BankEntity.GMC, ClientSegment.CORPORATE, false,
          TransactionType.INCOMING, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),

      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, true,
          TransactionType.OWN, CurrencyFlow.BTN_TO_FCY, Outcome.DENY, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, true,
          TransactionType.OWN, CurrencyFlow.FCY_TO_BTN, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, true,
          TransactionType.OWN, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, true,
          TransactionType.OUTGOING, CurrencyFlow.BTN_TO_FCY, Outcome.ALLOW,
          RequiredControl.POST_REPORTING),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, true,
          TransactionType.OUTGOING, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, true,
          TransactionType.INCOMING, CurrencyFlow.FCY_TO_BTN, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, true,
          TransactionType.INCOMING, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),

      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, false,
          TransactionType.OWN, CurrencyFlow.BTN_TO_FCY, Outcome.DENY, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, false,
          TransactionType.OWN, CurrencyFlow.FCY_TO_BTN, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, false,
          TransactionType.OWN, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, false,
          TransactionType.OUTGOING, CurrencyFlow.BTN_TO_FCY, Outcome.DENY, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, false,
          TransactionType.OUTGOING, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, false,
          TransactionType.INCOMING, CurrencyFlow.FCY_TO_BTN, Outcome.ALLOW, null),
      rule(BankEntity.GMC, ClientSegment.INDIVIDUAL, false,
          TransactionType.INCOMING, CurrencyFlow.FCY_TO_FCY, Outcome.ALLOW, null)
  );

  @Override
  public FxEligibilityDecision evaludate(FxEligibilityRequest req) {

    Cif cif = parseCif(req.getClientId());
    CurrencyFlow flow = currencyFlow(req.getCurrencyPair(), req.getDirection());
    Regulator regulator = regulator(cif.bankEntity());
    Rule rule = RULES.stream()
        .filter(candidate -> candidate.matches(cif, req.getTransactionType(), flow))
        .findFirst()
        .orElse(rule(cif.bankEntity(), cif.clientSegment(), cif.local(), req.getTransactionType(), flow,
            Outcome.DENY, null));

    FxEligibilityDecision decision = new FxEligibilityDecision();
    decision.setOutcome(rule.outcome());
    decision.setBankEntity(cif.bankEntity());
    decision.setClientSegment(cif.clientSegment());
    decision.setRegulator(regulator);
    decision.setControl(rule.control());
    return decision;
  }

  private static Rule rule(
      BankEntity bankEntity,
      ClientSegment clientSegment,
      Boolean local,
      TransactionType transactionType,
      CurrencyFlow flow,
      Outcome outcome,
      RequiredControl control) {

    return new Rule(bankEntity, clientSegment, local, transactionType, flow, outcome, control);
  }

  private Cif parseCif(String clientId) {
    if (clientId == null || !clientId.matches("\\d{10}")) {
      throw new IllegalArgumentException("clientId must be a 10 digit CIF number");
    }

    return new Cif(
        clientSegment(clientId.charAt(0)),
        localFlag(clientId.charAt(1)),
        bankEntity(clientId.charAt(2))
    );
  }

  private boolean localFlag(char value) {
    return switch (value) {
      case '0' -> true;
      case '1' -> false;
      default -> throw new IllegalArgumentException("Unsupported onshore/offshore flag in clientId: " + value);
    };
  }

  private ClientSegment clientSegment(char value) {
    return switch (value) {
      case '1' -> ClientSegment.INDIVIDUAL;
      case '2' -> ClientSegment.CORPORATE;
      default -> throw new IllegalArgumentException("Unsupported client segment in clientId: " + value);
    };
  }

  private BankEntity bankEntity(char value) {
    return switch (value) {
      case '6' -> BankEntity.BHUTAN;
      case '8' -> BankEntity.GMC;
      case '9' -> BankEntity.ADGM;
      default -> throw new IllegalArgumentException("Unsupported bank entity in clientId: " + value);
    };
  }

  private CurrencyFlow currencyFlow(CurrencyPair currencyPair, Direction direction) {
    String base = currencyPair.getBaseCurrency().getCode();
    String second = currencyPair.getSecondCurrency().getCode();
    String soldCurrency = direction == Direction.BUY ? second : base;
    String boughtCurrency = direction == Direction.BUY ? base : second;

    if ("BTN".equalsIgnoreCase(soldCurrency) && !"BTN".equalsIgnoreCase(boughtCurrency)) {
      return CurrencyFlow.BTN_TO_FCY;
    }
    if (!"BTN".equalsIgnoreCase(soldCurrency) && "BTN".equalsIgnoreCase(boughtCurrency)) {
      return CurrencyFlow.FCY_TO_BTN;
    }
    if (!"BTN".equalsIgnoreCase(soldCurrency) && !"BTN".equalsIgnoreCase(boughtCurrency)) {
      return CurrencyFlow.FCY_TO_FCY;
    }
    throw new IllegalArgumentException("Unsupported currency flow: " + currencyPair);
  }

  private Regulator regulator(BankEntity bankEntity) {
    return switch (bankEntity) {
      case BHUTAN -> Regulator.RMA;
      case GMC -> Regulator.GMCA;
      case ADGM -> null;
    };
  }

  private enum CurrencyFlow {
    BTN_TO_FCY,
    FCY_TO_BTN,
    FCY_TO_FCY
  }

  private record Cif(ClientSegment clientSegment, boolean local, BankEntity bankEntity) {
  }

  private record Rule(
      BankEntity bankEntity,
      ClientSegment clientSegment,
      Boolean local,
      TransactionType transactionType,
      CurrencyFlow flow,
      Outcome outcome,
      RequiredControl control) {

    private boolean matches(Cif cif, TransactionType requestedTransactionType, CurrencyFlow requestedFlow) {
      return bankEntity == cif.bankEntity()
          && clientSegment == cif.clientSegment()
          && (local == null || local == cif.local())
          && transactionType == requestedTransactionType
          && flow == requestedFlow;
    }
  }
}
