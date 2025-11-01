package todo.tasks;

import net.serenitybdd.core.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.Attribute;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.util.EnvironmentVariables;
import org.hamcrest.Matchers;
import todo.utils.UtilityQuestions;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.Tasks.*;
import static todo.pages.TodoHomePage.*;
import static todo.utils.UtilityQuestions.getAttributeValue;

public class NavigateToSite implements Task {
    EnvironmentVariables envVar;
    EnvironmentSpecificConfiguration envConfig;


    @Override
    public <T extends Actor> void performAs(T actor) {
        envConfig = EnvironmentSpecificConfiguration.from(envVar);
        actor.attemptsTo(Open.url(envConfig.getProperty("baseUrl")));

        actor.attemptsTo(WaitUntil.the(HOME_PAGE_HEADER, WebElementStateMatchers.isCurrentlyVisible()).forNoMoreThan(30).seconds());
        actor.should(seeThat("Todo Home Page is loaded successfully with header text : " + getAttributeValue(HOME_PAGE_HEADER, actor) + " ",
                UtilityQuestions.compareValues(getAttributeValue(HOME_PAGE_HEADER, actor), "todos"),
                Matchers.is(true)));

        String placeholder = Attribute.of(TODO_INPUT).named("placeholder").answeredBy(actor);
        actor.should(seeThat("Placeholder of todo input field  : " + placeholder + " ",
                UtilityQuestions.compareValues(placeholder, "What needs to be done?"),
                Matchers.is(true)));
    }

    public static NavigateToSite page() {
        return instrumented(NavigateToSite.class);
    }
}

