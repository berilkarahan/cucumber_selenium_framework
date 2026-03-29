package io.github.beril.step_definitions;

import io.cucumber.java.After;
import io.github.beril.utils.TestContextSetup;

import java.io.IOException;

public class Hooks {

    TestContextSetup testContextSetup;

    public Hooks(TestContextSetup testContextSetup) {
        this.testContextSetup = testContextSetup;
    }

    @After
    public void AfterScenario() throws IOException {

        testContextSetup.testBase.WebDriverManager().quit();

    }
}
