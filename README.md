# Screenplay Demo Project

UI test automation with **Serenity BDD**, **Cucumber** and the **Screenplay pattern**.

The test cases are ported from an older QA training project. The original site
(`automationpractice.com`) has been offline for years, so the scenarios were
repointed while keeping their intent, structure and traceability tags:

| User story | Ported TCs | Site under test |
|---|---|---|
| US1_Login | TC:1, TC:2, TC:3, TC:4 | saucedemo.com |
| US2_Purchase | TC:10 | saucedemo.com |
| US3_DataTables | TC:30, TC:31 | datatables.net |

`TC:4` (locked out account) is new: saucedemo exposes a locked user, which the
original site had no equivalent for.

## Stack

| Component | Version |
|---|---|
| Serenity BDD | 5.3.11 |
| Cucumber | 7.34.7 |
| Selenium | 4.48.0 |
| JUnit | 6.1.3 |
| Target bytecode | Java 21 |

Verified on JDK 26.0.2.1, Maven 3.9.16, Chrome 151 (macOS, Apple Silicon).

## Running

```bash
mvn clean verify
```

```bash
open target/site/serenity/index.html
```

Expected: **7 test cases, all passing.**

### Running a subset

The tag taxonomy comes from the original project and drives both filtering and
the requirements grouping in the Serenity report:

- `@Epic:<n>-<name>` on the feature
- `@US:<n>_<name>` on the feature
- `@TC:<n>` on each scenario

```bash
mvn clean verify -Dcucumber.filter.tags="@US:1_Login"
```

```bash
mvn clean verify -Dcucumber.filter.tags="@TC:10"
```

If a filter matches no scenarios, Serenity has nothing to aggregate and the
build fails. That is expected, not a broken filter.

## Configuration, secrets and test data

**No credential, URL or piece of personal data is written in a feature file, a
step definition or a task.** Everything is externalised and referenced by name.

Resolution order, implemented once in `config/ConfiguredValue`:

1. **Environment variable** - injected by CI, or from a local `.env` (git-ignored)
2. **`serenity.conf`** - `environments.<env>.<path>`

The environment variable always wins. A value configured in neither place
throws with the exact variable name to set, instead of silently using a wrong
default.

| What | Config path | Environment variable |
|---|---|---|
| Page URLs | `pages.login` | `PAGE_URL_LOGIN` |
| | `pages.data.tables` | `PAGE_URL_DATA_TABLES` |
| Credentials | `users.<profile>.username` | `SAUCE_<PROFILE>_USERNAME` |
| | `users.<profile>.password` | `SAUCE_<PROFILE>_PASSWORD` |
| Checkout details | `checkout.customer.first.name` | `CHECKOUT_FIRST_NAME` |
| | `checkout.customer.last.name` | `CHECKOUT_LAST_NAME` |
| | `checkout.customer.postal.code` | `CHECKOUT_POSTAL_CODE` |

Features navigate by **page key**, not by URL. The step is parameterised:

```gherkin
Given the user is on the "login" page
When the user returns to the "login" page
```

`"login"` is the `pages.<key>` path above, resolved by `NavigateTo.thePage(key)`
through `ConfiguredValue`. Adding a page means adding a `pages.<key>` entry in
`serenity.conf` (and optionally a `PAGE_URL_<KEY>` override) - no new step.

Copy `.env.example` to `.env` and fill it in, or export the variables directly.
`.env` is git-ignored and must never be committed.

```bash
SAUCE_STANDARD_PASSWORD='...' mvn clean verify -Dcucumber.filter.tags="@TC:1"
```

Actors never see a literal password: they carry an `Authenticate` ability that
knows only a profile name (`standard`, `locked`, `invalid`) and resolves the
values at runtime. Switching environment changes the credentials with no code
change.

The defaults in `serenity.conf` are the **public** saucedemo demo credentials,
printed on its own login page, so the suite runs out of the box. In a real
project you would delete those default lines and let a missing variable fail
loudly.

### Environments

```bash
mvn clean verify -Denvironment=staging
```

`default` targets production saucedemo with public credentials. `staging`
deliberately defines **no** passwords, so they must come from the environment.

## Project structure

```
src/test/java/com/
├── config/         ConfiguredValue         env-var / serenity.conf resolution
│                   CheckoutCustomer        checkout data, kept out of the feature files
├── stepdefinitions/                        glue: Gherkin <-> Screenplay
│   ├── global/         SetupStepDefinitions (@Before stage)
│   │                   CommonStepDefinitions (steps shared by >1 feature)
│   ├── login/          LoginStepDefinitions
│   ├── purchase/       PurchaseStepDefinitions
│   └── data_tables/    DataTableStepDefinitions
├── runners/        CucumberTestSuite
└── screenplay/     the Screenplay pattern only
    └── core/
        ├── abilities/      Authenticate            what the actor CAN do (carries credentials)
        ├── elements/       Element + type enums    Targets, resolved from a string (see below)
        ├── tasks/          LogIn, AddProductToCart what the actor DOES
        ├── questions/      TheCart, TheOrder, ...  what the actor ASKS
        └── actions/        JsClick, JsEnter,       documented workarounds, see below
                            MoveOver

src/test/resources/
├── features/us1_login/ us2_purchase/ us3_data_tables/
└── serenity.conf
```

## Elements: Targets resolved from a string

Tasks, questions and actions do not reference page objects. They ask for an
element by a human-readable string and `elements/Element` returns the Serenity
`Target`. The string can live wherever is convenient: in a feature file, in a
step definition, or inside the task/question itself.

```java
new Element().getElement("login button");   // -> Target.the("login button").located(By.id("login-button"))
```

`Element.getElement(String)` routes by how many sets of single quotes the
description carries:

- **no quotes** - a static element. The **last word is the type** (the catalogue
  enum: `button`, `label`, `title`, `field`, `link`, `badge`, `item`, `header`,
  `row`, `cell`) and the rest, trimmed, is the **key** looked up in that enum.
  `"login button"` -> `Button.getElement("login")`.
- **one set** - a dynamic element with one runtime value, handled by
  `ElementConstructor` (its own enums with a `%s` placeholder). The quoted text
  is injected. `"add to cart 'sauce-labs-backpack' button"`.
- **two sets** - a dynamic element with two runtime values, handled by
  `ElementConstructor2` (`%s` and `%S` placeholders, injected literally so `%S`
  does not upper-case its value).

Each catalogue enum lists the elements it knows as `(key, SelectorType,
content)` and exposes a **package-private** `getElement(...)`, so it is only ever
called through `Element`. Multiple spaces in a description (e.g. text split
around the quotes) are collapsed to one before parsing. To add an element, add a
constant to the matching enum - or a new type enum plus a case in
`Element.dispatch`.

## Notes for maintainers

Non-obvious things that cost real debugging time.

**Never give one method two Cucumber annotations with the same text.**
`@Given("...")` plus `@When("...")` on the same method with an identical phrase
is a duplicate step definition - Cucumber matches on text alone, keywords are
only sugar. The failure mode is vicious: the glue half-loads, **the first
scenario of the first feature silently disappears** and every remaining
scenario reports PENDING with no error message. Use two distinct phrasings.

**Serenity cannot parse HOCON `${?VAR}` overrides.** Declaring a key twice
(`password = "x"` then `password = ${?VAR}`) is valid HOCON, but Serenity fails
with *"replace in parent not possible ConfigDelayedMerge"* and **silently
discards the whole serenity.conf**, falling back to defaults. That is why the
environment-variable override is implemented in `ConfiguredValue` instead.

**WebDriver's native input does not work on saucedemo (Chrome 151).** Verified
with plain Selenium, outside Serenity:

- `element.click()` on the `<button>` add-to-cart controls is a no-op - the
  element is displayed, enabled and unobstructed (`elementFromPoint` returns the
  button itself), but nothing happens. A JavaScript click works.
- On the checkout form, after `element.click()` or `Actions.moveToElement().click()`,
  `document.activeElement` stays `BODY`, so `sendKeys` writes nothing and the
  form submits empty with no validation error.

Hence `actions/JsClick` and `actions/JsEnter`. The login page is
unaffected and uses the standard actions. **Prefer the standard `Click` and
`Enter` everywhere**; these two exist for a specific, reproducible failure. If a
future Chrome or Selenium fixes this, delete them.

**A single wide Gherkin table is not a `List<String>`.** Declare the parameter
as `DataTable` and take `asLists().get(0)`; otherwise Cucumber throws
*"the table was too wide to use it"*.

**React renders asynchronously.** The cart badge and the order summary appear
after their click resolves, so tasks wait with `WaitUntil(... isVisible())`
rather than asserting immediately.

**`serenity:check` is the only safety net.** With the Cucumber engine, Surefire
always reports `Tests run: 0` - the real count comes from Serenity's reporter.
Remove that execution from `pom.xml` and CI goes green with red tests.

**Use `@SelectPackages`, not `@SelectClasspathResource`,** in the runner.
Cucumber 7.34.7 warns about the latter.

**Check releases in `maven-metadata.xml`, not the search index.**
`search.maven.org` reported Serenity 4.2.34 as latest while Maven Central's
metadata said 5.3.11.

```bash
curl -s https://repo.maven.apache.org/maven2/net/serenity-bdd/serenity-core/maven-metadata.xml | grep release
```

**Java 26 emits a Gson warning during report generation.** Serenity's result
JSON is deserialised by Gson, which writes `final` fields reflectively. Nothing
is broken. It can be silenced with `--enable-final-field-mutation=ALL-UNNAMED`
in `.mvn/jvm.config`, but that is deliberately not done: an unrecognised flag
stops the JVM from starting at all, so the project would no longer build on
Java 21. Set it in IntelliJ under Maven Runner -> VM Options if it bothers you.

## What was deliberately left behind from the original project

- **Credentials hardcoded in an enum** (`AUTORIZADO("...", "testing@...", "testing")`)
  - now resolved from the environment.
- **A static singleton stage setup** that cached the actor across scenarios and
  broke under parallel execution - now `OnlineCast` per scenario.
- **A committed `chromedriver.exe`** - Selenium Manager downloads the driver.
- **`serenity.properties`** - replaced by `serenity.conf`, which supports
  `environments` blocks.
- **A JUnit 4 runner** (`@RunWith(CucumberWithSerenity.class)`) pinned to a
  single hardcoded tag.

## Security

Dependencies are scanned against [OSV.dev](https://osv.dev): **0 known
vulnerabilities.** Three transitive dependencies ship vulnerable versions even
on Serenity 5.3.11 and are pinned in `dependencyManagement` - do not remove
them without re-scanning:

| Dependency | Pinned to | Reason |
|---|---|---|
| `com.fasterxml.jackson:jackson-bom` | 2.21.5 | 10 advisories in 2.21.3, 3 of them HIGH |
| `org.jsoup:jsoup` | 1.23.2 | GHSA-pmhh-3w7g-xqp8 |
| `io.appium:java-client` | 10.1.1 | GHSA-28f5-38xr-jh2w (HIGH) |

## Next steps

- Parallel execution (the stage setup is already safe for it)
- API tests with `serenity-screenplay-rest`
- CI pipeline with credentials injected as secrets
