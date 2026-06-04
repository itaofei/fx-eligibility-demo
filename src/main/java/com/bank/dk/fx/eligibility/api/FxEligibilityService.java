package com.bank.dk.fx.eligibility.api;

import com.bank.dk.fx.eligibility.api.model.FxEligibilityDecision;
import com.bank.dk.fx.eligibility.api.model.FxEligibilityRequest;

public interface FxEligibilityService {

  FxEligibilityDecision evaludate(FxEligibilityRequest req);

}
