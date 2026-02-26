package stepDefinitions;

import io.cucumber.java.After;

public class Hooks {

    @After
    public void tearDown() {
        if(BaseClass.driver != null) {
            BaseClass.driver.quit();
        }
    }
}