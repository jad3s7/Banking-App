# Banking App

A Java banking application built as a **learn-by-doing project**. The source
contains only skeletons — every method body is a `TODO` with pseudocode
describing what to build. Your job: read the pseudocode, write the real code,
and make the tests pass.

## Project layout

```
src/main/java/
  banking/BankingApp.java        entry point — wires everything, runs a demo
  model/                         the "nouns": data + their rules
    Customer.java                a person who owns accounts
    Account.java                 abstract base: balance, deposit, withdraw
    CheckingAccount.java         extends Account — allows overdraft
    SavingsAccount.java          extends Account — earns interest
    Transaction.java             a record of money moving
  repository/                    in-memory storage (stands in for a database)
    CustomerRepository.java
    AccountRepository.java
    TransactionRepository.java
  service/                       the "verbs": business logic
    AccountService.java          deposit / withdraw / balance for one account
    TransferService.java         move money between two accounts
    BankService.java             high-level API: open accounts, customers
  exception/                     custom error types
    BankingException.java        base class (extends RuntimeException)
    AccountNotFoundException.java
    InsufficientFundsException.java

src/test/java/banking/
  model/                         unit tests for the model classes
  service/                       tests for the services (incl. end-to-end)
```

## How the pieces fit together

```
BankingApp.main
   └─> BankService            ("open an account", "create a customer")
         ├─> CustomerRepository / AccountRepository   (storage)
         ├─> AccountService      (deposit / withdraw on one account)
         └─> TransferService    (move money between accounts)
```

- **Model** classes know nothing about storage — they just hold data and
  enforce rules (e.g. "can't withdraw more than the balance").
- **Repositories** are dumb storage: `save(...)`, `findBy...(...)`.
- **Services** contain the business logic and coordinate repositories.
- **Tests** define what "correct" means. Write code until they're green.

## Build & test

```sh
mvn compile     # compile only
mvn test        # compile + run all tests
```

Requires Java 21+ (Maven picks it up automatically if it's your default JDK).

## Suggested order of work

1. `exception/` — three tiny classes, learn `extends` and `super(...)`
2. `model/Transaction.java` — constructor + `LocalDateTime.now()`;
   makes `TransactionTest` pass
3. `model/Customer.java`, `model/Account.java`, then the two subclasses —
   learn fields, constructors, getters, `abstract`, `@Override`
4. `repository/` — learn `Map`, `Optional`, `List`
5. `service/AccountService.java` — first real logic
6. `service/TransferService.java` — think carefully about ordering
7. `service/BankService.java` + `BankingApp.main` — wire it all together
8. Fill in the test TODOs as you go — tests first is even better

## Key concepts you'll meet

- **Encapsulation** — fields are `private`, access via getters/methods
- **Inheritance** — `CheckingAccount`/`SavingsAccount` extend `Account`
- **Polymorphism** — `getMinimumBalance()` gives each account type its own rule
- **Exceptions** — `throw` for errors, `try/catch` (or let them propagate) for handling
- **Optional** — a box that may or may not contain a value
- **Dependency injection** — services receive repositories via constructor
- **TDD-ish loop** — write/complete a test → write code → `mvn test` → fix → repeat
