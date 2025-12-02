package br.com.testePratico.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "br.com.testePratico.steps",
        tags = "@practiceForm or @booksApi",
        plugin = {"json:target/reports/CucumberReports.json"},
        monochrome = true,
        snippets = io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE
)
public class RunnerTest {
}

