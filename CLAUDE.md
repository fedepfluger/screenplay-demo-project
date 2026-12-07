# CLAUDE.md

Guidance for working in this repository. Read `README.md` for the full story;
this file is the short, operational version.

## What this is

Test automation with **Serenity BDD + Cucumber + the Screenplay pattern**.

- **UI**: `saucedemo.com` and `datatables.net` - 7 scenarios across US1_Login,
  US2_Purchase, US3_DataTables.
- **API**: `restful-booker.herokuapp.com` via `serenity-screenplay-rest` -
  US4_BookingApi, one feature per endpoint, 50 test cases. See "API testing" below.

## Commands

```bash
mvn clean verify                                              # everything (UI + API)
mvn clean verify -Dcucumber.filter.tags="@US:4_BookingApi"   # only the API suite
mvn clean verify -Dcucumber.filter.tags="not @Epic:4-API"    # only the UI suite
mvn clean verify -Dcucumber.filter.tags="@TC:10"             # a single tagged scenario
mvn clean verify -Denvironment=staging                       # a different environment
open target/site/serenity/index.html                         # the report
```

The API suite hits the public restful-booker demo, so it needs network access
and is prone to upstream flakiness.

- **`mvn test-compile`** is enough for a quick compile check without a browser.
- Surefire always prints `Tests run: 0` with the Cucumber engine. The real
  pass/fail count comes from **`serenity:check`** (bound to the `verify` phase) —
  trust that line, not Surefire. A build can be `BUILD SUCCESS` while
  `SERENITY TESTS: PENDING/FAILURE`: always read the Serenity summary.
- A filter that matches no scenarios fails the build by design.

## Conventions

- **All code and Gherkin is in English** (test data, step text, feature files).
- **No secrets, URLs or personal data in features/steps/tasks.** Everything is
  externalised and referenced by name, resolved in `config/ConfiguredValue`
  (env var wins over `serenity.conf`). See the README table for the keys.

## Architecture

```
src/test/java/com/
├── config/            ConfiguredValue, CheckoutCustomer   (env/conf resolution, test data)
├── stepdefinitions/   global/ (reusable, incl. ApiStepDefinitions) + login/ purchase/
│                      data_tables/ booking_api/ (per feature)
├── runners/           CucumberTestSuite
└── screenplay/core/
    ├── abilities/     Authenticate            (carries credentials by profile)
    ├── elements/      Element + type enums    (Targets resolved from a string — see below)
    ├── tasks/         what the actor DOES     (UI + REST: CreateABooking, Ping, …)
    ├── questions/     what the actor ASKS     (TheResponse for REST)
    ├── actions/       JsClick, JsEnter, MoveOver
    └── api/           BookingApi, Json, JsonResource, BodyOverrides, Authorization
```

### The Element pattern (most important, non-obvious)

Tasks/questions/actions do **not** reference page objects. They ask for an
element by a human-readable string and `elements/Element` returns the Serenity
`Target`:

```java
new Element().getElement("login button");   // -> By.id("login-button")
```

`Element.getElement(String)` routes by how many **single-quote sets** the
description has:

- **none** — static. Last word = type (the enum: `button`, `label`, `title`,
  `field`, `link`, `badge`, `item`, `header`, `row`, `cell`); the rest, trimmed,
  = key. `"login button"` → `Button.getElement("login")`.
- **one** — dynamic, one runtime value → `ElementConstructor` (own enums, `%s`
  placeholder). `"add to cart 'sauce-labs-backpack' button"`.
- **two** — dynamic, two runtime values → `ElementConstructor2` (`%s` and `%S`,
  replaced literally so `%S` does not upper-case).

To add an element: add a constant `(key, SelectorType, content)` to the matching
enum, or a new type enum **plus a case in `Element.dispatch`**. Enum
`getElement(...)` methods are package-private — only `Element` calls them.

### API testing (restful-booker)

One feature per endpoint under `features/us4_api/`. Request/response strategy:

- **Few fields** (`/auth`, filters, PATCH) → a Gherkin table in the scenario.
- **Many/nested fields** (`/booking`) → a JSON file in
  `api/requests/<endpoint>/<variant>.json`, loaded by `JsonResource`.
- **`BodyOverrides`** transforms one base file for many scenarios, with `*` as a
  wildcard ("leave alone") so a Scenario Outline changes one thing at a time:
  `overriding:` (set value), `removing:` (drop field), `adding:` (set by
  dot-path; also builds GET query strings).
- **Response = contract, not content.** Validate against
  `api/schemas/<endpoint>/response.schema.json` (JSON Schema draft-04,
  `required` = mandatory, nested objects in a `$ref`'d sub-schema) via
  `the response satisfies the "<endpoint>" contract`. **Error** responses are
  plain text, so those assert `the response body contains "..."`.
- **Auth**: `Authorization` applies a scheme passed as a step parameter —
  `token` (cookie from `/auth`, remembered on the actor), `basic`, `none`,
  `invalid token`. Credentials are **never** inline: `valid`/`basic` resolve
  `api.auth.*` from config/env, same rule as the UI suite.
- restful-booker's dataset **rotates** — stateful scenarios create their own
  booking first (`Given a booking exists`, remembers `bookingid` on the actor).
- **Ground every assertion in real API behaviour** (probe with curl first). It
  is inconsistent: missing mandatory is 500 on POST but 400 on PUT; invalid type
  is coerced (200); bad Content-Type is 500; delete returns 201.

## Gotchas that cost real debugging time

- **Never put the same step text on two methods** (even with different
  `@Given/@When` keywords — Cucumber matches on text). It half-loads the glue:
  the first scenario silently disappears and the rest go PENDING with no error.
- **Serenity cannot parse HOCON `${?VAR}` overrides** — it silently discards the
  whole `serenity.conf`. That is why env-var overriding lives in
  `ConfiguredValue`, not in the config file.
- **Native WebDriver input is a no-op on saucedemo (Chrome).** Hence
  `actions/JsClick` and `actions/JsEnter`. Prefer standard `Click`/`Enter`
  everywhere else; a plain hover (`MoveOver`) is unaffected.
- **A wide Gherkin table is a `DataTable`, not `List<String>`** — use
  `asLists().get(0)`.
- Cucumber glue scans subpackages, so `com.stepdefinitions` covers
  `global/`, `login/`, etc. — no need to touch the runner when adding a package.
- Use `@SelectPackages`, not `@SelectClasspathResource`, in the runner.

## Dependency security

Three transitive deps ship vulnerable versions even on Serenity 5.3.11 and are
pinned in `dependencyManagement` (jackson-bom, jsoup, appium). Re-scan against
OSV.dev before removing a pin. IntelliJ may still flag `serenity-core` — that is
a false positive (it reads serenity-core's own POM, not the resolved tree).
