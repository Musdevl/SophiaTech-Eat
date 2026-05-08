package fr.unice.polytech.cucumber_test;


import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

@Suite
@SelectClasspathResource("features/restaurant")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "fr.unice.polytech.cucumber_test.steps.restaurant")

public class RunRestaurantCucumberTest {
}
