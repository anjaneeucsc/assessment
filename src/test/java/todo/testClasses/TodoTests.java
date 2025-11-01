package todo.testClasses;

import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.MoveMouse;
import net.thucydides.core.annotations.Title;
import net.thucydides.core.annotations.WithTag;
import net.thucydides.core.annotations.WithTags;
import org.hamcrest.Matchers;

import static net.serenitybdd.screenplay.actions.Hit.the;
import static org.openqa.selenium.Keys.ENTER;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import todo.tasks.NavigateToSite;
import todo.testData.TestData;
import todo.utils.UtilityQuestions;
import todo.utils.WaitForSpecifiedTime;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static todo.pages.TodoHomePage.*;
import static todo.utils.UtilityQuestions.getAttributeValue;

@RunWith(SerenityRunner.class)
public class TodoTests {

    Actor admin = Actor.named("Admin");
    public WebDriver webDriver;
    private static final Logger logger = LoggerFactory.getLogger(WaitForSpecifiedTime.class);

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(true);
        webDriver = new ChromeDriver(options);
        admin.can(BrowseTheWeb.with(webDriver));
        admin.attemptsTo(NavigateToSite.page(), WaitForSpecifiedTime.implicitWaitForSec(1));
    }

    @Test
    @WithTags(value = {
            @WithTag("RegressionTest"),
            @WithTag("ToDoTests")
            // @WithTag(ZEPHYR.TESTID+ "FPAA-23422")  // if we have Zephyr test cases , we can link and execute in jenkins
    })

    @Title("Add multiple todo items to todo list and validate entered items and count are matching ")
    public void validateAddingMultipleTodoItemsToTheTodoList() {
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM1.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM2.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM3.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));

        String itemCountInTodoList = getAttributeValue(TODO_COUNT, admin).replaceAll("[^0-9]", "" + " ").replaceAll("\\s+", "");
        admin.should(seeThat("Validate todo item count : " + itemCountInTodoList,
                UtilityQuestions.compareValues(itemCountInTodoList, "3"),
                Matchers.is(true)));

        admin.should(seeThat("Validate items left text with the todo count :  " + getAttributeValue(TODO_COUNT, admin),
                UtilityQuestions.compareValues(getAttributeValue(TODO_COUNT, admin), itemCountInTodoList + " items left!"), Matchers.is(true)));

        List<WebElementFacade> todoList = null;
        List<String> todoListItems = new ArrayList<>();
        List<String> enteredTodoListItems = new ArrayList<>();

        todoList = TODO_ITEMS_IN_LIST.resolveAllFor(admin).stream().collect(Collectors.toList());

        for (int i = 0; i < todoList.size(); i++) {
            todoListItems.add(todoList.get(i).getText());
        }
        logger.info("Number of items in todo list --{}", todoListItems.size());

        enteredTodoListItems.add(TestData.TODO_ITEM1.getTestData());
        enteredTodoListItems.add(TestData.TODO_ITEM2.getTestData());
        enteredTodoListItems.add(TestData.TODO_ITEM3.getTestData());

        admin.should(seeThat("Validate number of items in todo list :  " + todoList.size(),
                UtilityQuestions.compareValues(todoListItems.size(), 3), Matchers.is(true)));

        admin.should(seeThat("Validate items showing in todo list are same as the items entered : " + todoListItems,
                UtilityQuestions.compareBoolean(enteredTodoListItems.equals(todoListItems), true), Matchers.is(true)));
    }

    @Test
    @Title("validate complete todo item and check completed and active sections")
    public void validateCompletedToDoItemAndCheckCompletedAndActiveSections() {
  admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM1.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM2.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM3.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));

        String itemCountInTodoList = getAttributeValue(TODO_COUNT, admin).replaceAll("[^0-9]", "" + " ").replaceAll("\\s+", "");
        admin.should(seeThat("Validate todo item count : " + itemCountInTodoList,
                UtilityQuestions.compareValues(itemCountInTodoList, "3"),
                Matchers.is(true)));

        List<WebElementFacade> todoList = null;
        List<String> todoListItems = new ArrayList<>();
        List<String> enteredTodoListItems = new ArrayList<>();

        todoList = TODO_ITEMS_IN_LIST.resolveAllFor(admin).stream().collect(Collectors.toList());

        for (int i = 0; i < todoList.size(); i++) {
            todoListItems.add(todoList.get(i).getText());
        }
        logger.info("Number of items in todo list --{}", todoListItems.size());

        enteredTodoListItems.add(TestData.TODO_ITEM1.getTestData());
        enteredTodoListItems.add(TestData.TODO_ITEM2.getTestData());
        enteredTodoListItems.add(TestData.TODO_ITEM3.getTestData());

        admin.should(seeThat("Validate number of items in todo list :  " + todoList.size(),
                UtilityQuestions.compareValues(todoListItems.size(), 3), Matchers.is(true)));

        admin.attemptsTo(Click.on(TODO_ITEMS_SELECT_TOGGLE));

        itemCountInTodoList = getAttributeValue(TODO_COUNT, admin).replaceAll("[^0-9]", "" + " ").replaceAll("\\s+", "");
        admin.should(seeThat("Validate todo item count after complete item: " + itemCountInTodoList,
                UtilityQuestions.compareValues(itemCountInTodoList, "2"),
                Matchers.is(true)));

        admin.attemptsTo(Click.on(ACTIVE_TODO_ITEMS));
        todoList = TODO_ITEMS_IN_LIST.resolveAllFor(admin).stream().collect(Collectors.toList());

        admin.should(seeThat("Validate number of items in Active todo list :  " + todoList.size(),
                UtilityQuestions.compareValues(todoList.size(), 2), Matchers.is(true)));

        admin.attemptsTo(Click.on(COMPLETED_TODO_ITEMS));
        todoList = TODO_ITEMS_IN_LIST.resolveAllFor(admin).stream().collect(Collectors.toList());

        admin.should(seeThat("Validate number of items in Completed todo list :  " + todoList.size(),
                UtilityQuestions.compareValues(todoList.size(), 1), Matchers.is(true)));


        admin.attemptsTo(Click.on(CLEAR_COMPLETED));
        todoList = TODO_ITEMS_IN_LIST.resolveAllFor(admin).stream().collect(Collectors.toList());

        admin.should(seeThat("Validate clear completed items and check list size is :  " + todoList.size(),
                UtilityQuestions.compareValues(todoList.size(), 0), Matchers.is(true)));


    }

    @Test
    @Title("validate clear completed todo items")
    public void validateClearCompletedTodoItems() {
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM1.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM2.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM3.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));
        List<WebElementFacade> todoList = null;

        admin.attemptsTo(Click.on(TODO_ITEMS_SELECT_TOGGLE));

        admin.attemptsTo(Click.on(COMPLETED_TODO_ITEMS));
        todoList = TODO_ITEMS_IN_LIST.resolveAllFor(admin).stream().collect(Collectors.toList());

        admin.should(seeThat("Validate number of items in Completed todo list :  " + todoList.size(),
                UtilityQuestions.compareValues(todoList.size(), 1), Matchers.is(true)));

        admin.attemptsTo(Click.on(CLEAR_COMPLETED));
        todoList = TODO_ITEMS_IN_LIST.resolveAllFor(admin).stream().collect(Collectors.toList());

        admin.should(seeThat("Validate clear completed items and check list size is :  " + todoList.size(),
                UtilityQuestions.compareValues(todoList.size(), 0), Matchers.is(true)));
    }

    @Test
    @Title("Delete todo item from todo list")
    public void validateDeletingTodoItem() {
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM1.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM2.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT));
        admin.attemptsTo(Enter.theValue(TestData.TODO_ITEM3.getTestData()).into(TODO_INPUT), the(ENTER).into(TODO_INPUT),WaitForSpecifiedTime.implicitWaitForSec(5));

        String itemCountInTodoList = getAttributeValue(TODO_COUNT, admin).replaceAll("[^0-9]", "" + " ").replaceAll("\\s+", "");
        admin.should(seeThat("Validate todo item count : " + itemCountInTodoList,
                UtilityQuestions.compareValues(itemCountInTodoList, "3"),
                Matchers.is(true)));

        admin.attemptsTo(
                MoveMouse.to(TODO_ITEMS_SELECT_TOGGLE),          // Step 1: Hover over the row
                Click.on(DELETE_TODO_ITEM)   ,WaitForSpecifiedTime.implicitWaitForSec(5)
        );

        itemCountInTodoList = getAttributeValue(TODO_COUNT, admin).replaceAll("[^0-9]", "" + " ").replaceAll("\\s+", "");
        admin.should(seeThat("Validate todo item count after deleting: " + itemCountInTodoList,
                UtilityQuestions.compareValues(itemCountInTodoList, "2"),
                Matchers.is(true)));
    }

}
