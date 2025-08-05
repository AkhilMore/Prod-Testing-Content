package Runnerfile;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="C:\\Users\\Akhil.More.EXT\\eclipse-workspace\\ProdTestingContent\\feature\\loginsuper.feature",
				glue="StepDefprod",
				plugin= {"pretty", "html:target/cucumber-reports.html"}
		
		
		)



public class Runsuper {

}
