
### Prerequisites

Set your LambdaTest credentials as environment variables before running any suite:

```bash
export LT_USERNAME=<your-username>
export LT_ACCESS_KEY=<your-access-key>
```

### eCommerce Playground tests (Selenium + TestNG)

These tests run against https://ecommerce-playground.lambdatest.io/ on the LambdaTest grid.

| Class | Test | What it checks |
|---|---|---|
| `com.lambdatest.EcommerceStorefrontTest` | `searchReturnsMatchingProducts` | Searching "iPhone" opens "Search - iPhone" and every result title contains "iPhone" |
| `com.lambdatest.EcommerceStorefrontTest` | `addToCartShowsProductInCart` | Adding the iPhone product (`product_id=55`) to the cart shows it on the cart page |
| `com.lambdatest.EcommerceLoginAccessibilityTest` | `invalidLoginShowsWarning` | Logging in with an unknown e-mail shows "No match for E-Mail Address and/or Password"; runs with accessibility scanning and takes a SmartUI screenshot (`login-page`) |
| `com.lambdatest.EcommerceCartPricingTest` | `cartAppliesPromoPriceToIphone` | **Fails on purpose, for demoing HyperExecute AI RCA.** Expects the iPhone at a $100.00 promo price in the cart; the store charges $123.20. Set `EXPECTED_PROMO_PRICE` to `"$123.20"` to make it pass |
| `com.lambdatest.EcommerceMobileSearchTest` | `mobileSearchOpensProductPage` | In Chrome on a real Android device (Pixel, Android 11), the "iPhone" search results all contain "iPhone" and the first result opens a product page with an Add to Cart button. Needs Real Device Automation on your plan |

```
Run all four classes in parallel (includes the intentionally failing pricing test)
     mvn test -Dsuite=parallel.xml

Run only the real-device mobile test
     mvn test -Dsuite=mobile.xml

Run the storefront tests on Chrome, Firefox and Edge (also runs TestNGTodo3)
     mvn test -Dsuite=testng_parallel.xml

Run only the login / accessibility test
     mvn test -Dsuite=accessibility.xml

Run a single class
     mvn test -Dsuite=parallel.xml -Dtest=com.lambdatest.EcommerceStorefrontTest -DfailIfNoTests=false
```

`EcommerceStorefrontTest` extends `LambdaTestBase`, which reads the `browser`, `version`, `platform` and `build` suite parameters and defaults to Chrome / latest / Windows 10 when a suite does not set them.

### Other suites

```
To run single test (Web Browser Automation) use below command
     mvn test -D suite=single.xml

To run single test (Android App Automation) use below command
     mvn test -D suite=android_single.xml

To run parallel test (Android App Automation) use below command
     mvn test -D suite=android_parallel.xml

To run single test (iOS App Automation) use below command
     mvn test -D suite=iOS_single.xml

To run parallel test (iOS App Automation) use below command
     mvn test -D suite=iOS_parallel.xml

To run Cypress Test use below command
     npm test

To run playwright Test - Single Thread
     node playwright_single.js

To run playwright Test - Parallel 3 Thread's
     node playwright_parallel.js

```

### Visual UI Tests with Selenium

Navigate to https://smartui.lambdatest.com/projects

1. Run command ```   mvn test -D suite=visual_baseline.xml -Denv.project=<NAME_OF_THE_CUSTOMER> ```
2. run command ```  mvn test -D suite=visualchangebuild.xml -Denv.project=<NAME_OF_THE_CUSTOMER> ```

Runs will be reflected in the smartUI dashboard with the same project name as passed in maven commands((NAME_OF_THE_CUSTOMER) ) above

### Run test with Hyperexecute

`testng_hyperexecute_autosplit_sample.yaml` runs the eCommerce tests on Windows VMs (`runson: win`). Real-device sessions from HyperExecute Linux VMs have been rejected as "Real Mobile Automation not allowed on your current plan", even though the plan includes it, while the same sessions started from Windows VMs. It discovers one scenario per class listed in `parallel.xml` and runs each class with `mvn test -Dsuite=parallel.xml -Dtest=<class>`.

Download the HyperExecute CLI for your OS from https://www.lambdatest.com/support/docs/hyperexecute-cli-run-tests-on-hyperexecute-grid/ and place it in the repo root (it is not committed).

Run the CLI from **Git Bash** on Windows. Test discovery runs on your machine with `sed`, which PowerShell and cmd do not have.

```bash
./hyperexecute.exe --user "$LT_USERNAME" --key "$LT_ACCESS_KEY" --config testng_hyperexecute_autosplit_sample.yaml --download-artifacts --force-clean-artifacts
```

Other config:

```bash
./hyperexecute.exe --user "$LT_USERNAME" --key "$LT_ACCESS_KEY" --config hyperexecute.yaml --download-artifacts --force-clean-artifacts -v
```

To add or remove a class from the HyperExecute job, edit `parallel.xml`. Delete the line rather than commenting it out, because discovery would still pick up a commented `<class name="...">`.

Runs started from ServiceNow or the **HyperExecute run** GitHub workflow can choose the suite: `parallel.xml` (all 4 tests) or `quick_check.xml` (1 passing and 1 intentionally failing test). The workflow puts the chosen file into the HyperExecute YAML for that run. To offer another suite, add its file name to the `suite` options in `.github/workflows/hyperexecute.yml` and to the Test Suite choices in ServiceNow.

### Pull requests

1. A pull request from a branch in this repository that changes `src/test` creates a HyperExecute Run record in ServiceNow (`pr-tests.yml`). Forks are ignored.
2. ServiceNow starts `hyperexecute.yml`, which runs only the tests that the pull request adds or changes, or the full suite if it changes none.
3. If tests fail, ServiceNow sends the RCA and recommendation to Claude (`claude-fix.yml`). Claude can only edit `src/test/java`. The workflow compiles the change, pushes it to the branch, comments on the pull request, and starts the tests again.
4. After 3 fixes, or if Claude thinks the product is at fault, it stops for a person. Nothing is merged automatically.

Secrets: `LT_USERNAME`, `LT_ACCESS_KEY`, `SNOW_CALLBACK_BASE`, `SNOW_CALLBACK_TOKEN`, and `CLAUDE_CODE_OAUTH_TOKEN` (or `ANTHROPIC_API_KEY`).

Runs will be reflected in the Hyperexecute dashboard here https://hyperexecute.lambdatest.com/hyperexecute/jobs
