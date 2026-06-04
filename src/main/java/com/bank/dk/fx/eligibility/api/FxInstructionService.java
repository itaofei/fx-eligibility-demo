package com.bank.dk.fx.eligibility.api;

import com.bank.dk.fx.eligibility.api.model.FxInstruction;

public interface FxInstructionService {

  FxInstruction getInstruction(String source, String destination);

}
