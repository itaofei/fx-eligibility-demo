# FX Eligibility Demo

FX Eligibility Demo is a Spring Shell command-line application for evaluating whether an FX instruction is allowed for a client.

The application accepts a client CIF number, transaction type, and currency input, derives the FX instruction direction, and evaluates it against the eligibility rules.

## Tech Stack

- Java 17
- Spring Boot 3.3.6
- Spring Shell 3.3.0
- Maven
- JUnit 5

## Run The Application

```bash
mvn spring-boot:run
```

After startup, the interactive shell prompt appears:

```text
shell:>
```

## Run Tests

```bash
mvn test
```

## Shell Command

Use the `trade` command to evaluate an FX instruction:

```bash
trade --cid <client-id> --tt <transaction-type> --src <source-currency> --dst <destination-currency>
```

Example commands:

```bash
trade --cid 2060000001 --tt OWN --src USD --dst BTN
trade --cid 2060000001 --tt OUTGOING --src BTN --dst USD
trade --cid 1180000001 --tt INCOMING --src USD --dst BTN
```

## Transaction Types

Supported transaction types are:

- `OWN`: Cross-currency conversion for first-party instructions
- `OUTGOING`: FX-linked outgoing payment
- `INCOMING`: FX-linked incoming payment

## CIF Number Structure

The `--cid` argument is treated as a 10-digit CIF number.

| Position | Field | Length | Description |
| --- | --- | --- | --- |
| 1 | Customer segment | 1 digit | `1` = individual, `2` = corporate |
| 2 | Onshore/offshore flag | 1 digit | `0` = local/onshore, `1` = international/offshore |
| 3 | Bank entity | 1 digit | `6` = Bhutan, `8` = GMC, `9` = ADGM |
| 4-10 | Sequence number | 7 digits | Client sequence number |

Example:

```text
2060000001
```

This means:

- `2`: corporate client
- `0`: local/onshore
- `6`: Bhutan bank entity
- `0000001`: sequence number

## FX Instruction Direction

The application stores supported currency pairs in a normalized form. User input is converted into an `FxInstruction`, which contains both the normalized `CurrencyPair` and the customer `Direction`.

For example, if the stored currency pair is `USD/BTN`:

| User input | Normalized pair | Direction | Meaning |
| --- | --- | --- | --- |
| `--src USD --dst BTN` | `USD/BTN` | `SELL` | Customer sells USD and buys BTN |
| `--src BTN --dst USD` | `USD/BTN` | `BUY` | Customer buys USD and sells BTN |

Eligibility currency flow is derived from both the normalized pair and the direction:

- `BTN_TO_FCY`: customer sells BTN and buys foreign currency
- `FCY_TO_BTN`: customer sells foreign currency and buys BTN
- `FCY_TO_FCY`: customer sells one foreign currency and buys another foreign currency

## Eligibility Result

The `trade` command returns an `FxEligibilityDecision` with:

- `outcome`: `ALLOW` or `DENY`
- `bankEntity`: parsed bank entity from the CIF number
- `clientSegment`: parsed client segment from the CIF number
- `regulator`: regulator for the bank entity, such as `RMA` or `GMCA`
- `control`: additional required control, such as `BTFN_APPROVAL` or `POST_REPORTING`, when applicable

Example output:

```text
FxEligibilityDecision{outcome=ALLOW, bankEntity=BHUTAN, clientSegment=CORPORATE, regulator=RMA, control=null}
```

## High-Level Flow

```mermaid
sequenceDiagram
    actor User
    participant Shell as Spring Shell
    participant Cmd as FxEligibilityTestCommands
    participant Instruction as FxInstructionService
    participant Service as FxEligibilityService

    User->>Shell: trade --cid --tt --src --dst
    Shell->>Cmd: trade(cid, tt, src, dst)
    Cmd->>Instruction: getInstruction(src, dst)
    Instruction-->>Cmd: FxInstruction(currencyPair, direction)
    Cmd->>Cmd: Build FxEligibilityRequest
    Cmd->>Service: evaludate(request)
    Service->>Service: Parse CIF and derive currency flow
    Service->>Service: Match eligibility rules
    Service-->>Cmd: FxEligibilityDecision
    Cmd-->>Shell: FxEligibilityDecision
    Shell-->>User: Display decision
```
