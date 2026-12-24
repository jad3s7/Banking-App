# Banking App

A Java banking application built as a **learn-by-doing project**. It is a
fully working, in-memory banking system — domain models, repositories,
services, and a runnable demo — with a complete JUnit test suite (48 tests,
all green). Read it top to bottom to see encapsulation, inheritance,
polymorphism, exceptions, and `Optional` in action.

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
- **Tests** define what "correct" means — `mvn test` runs all 48.

## Build, test & run

```sh
mvn compile     # compile only
mvn test        # compile + run all tests
java -cp target/classes banking.BankingApp   # run the demo (after mvn compile)
```

Requires Java 21+ (Maven picks it up automatically if it's your default JDK).

## Reading order (also the order it was built in)

1. `exception/` — three tiny classes, learn `extends` and `super(...)`
2. `model/Transaction.java` — constructor + `LocalDateTime.now()`
3. `model/Customer.java`, `model/Account.java`, then the two subclasses —
   learn fields, constructors, getters, `abstract`, `@Override`
4. `repository/` — learn `Map`, `Optional`, `List`
5. `service/AccountService.java` — first real logic
6. `service/TransferService.java` — think carefully about ordering
   (withdraw before deposit, so a failed transfer moves nothing)
7. `service/BankService.java` + `BankingApp.main` — wire it all together

## Key concepts you'll meet

- **Encapsulation** — fields are `private`, access via getters/methods
- **Inheritance** — `CheckingAccount`/`SavingsAccount` extend `Account`
- **Polymorphism** — `getMinimumBalance()` gives each account type its own rule
- **Exceptions** — `throw` for errors; failed operations record no transaction
- **Optional** — repositories return `Optional` instead of `null`
- **Dependency injection** — services receive repositories via constructor
- **TDD-ish loop** — write/complete a test → write code → `mvn test` → fix → repeat
