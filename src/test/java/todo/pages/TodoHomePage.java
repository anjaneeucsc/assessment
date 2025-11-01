package todo.pages;

import net.serenitybdd.screenplay.targets.Target;

public class TodoHomePage {
    public static final Target HOME_PAGE_HEADER = Target.the("HOME_PAGE_HEADER").locatedBy("//header[@class='header']/h1");
    public static final Target TODO_INPUT = Target.the("TODO_INPUT").locatedBy("//input[@id='todo-input']");
    public static final Target TODO_COUNT = Target.the("TODO_COUNT").locatedBy("//span[@class='todo-count']");
    public static final Target TODO_ITEMS_IN_LIST = Target.the("TODO_ITEMS_IN_LIST").locatedBy("//label[@data-testid='todo-item-label']");
    public static final Target TODO_ITEMS_SELECT_TOGGLE = Target.the("TODO_ITEMS_SELECT_TOGGLE").locatedBy("//input[@data-testid='todo-item-toggle']");
    public static final Target ACTIVE_TODO_ITEMS = Target.the("ACTIVE_TODO_ITEMS").locatedBy("//a[text()='Active']");
    public static final Target COMPLETED_TODO_ITEMS = Target.the("COMPLETED_TODO_ITEMS").locatedBy("//a[text()='Completed']");
    public static final Target CLEAR_COMPLETED = Target.the("CLEAR_COMPLETED").locatedBy("//button[text()='Clear completed']");
    public static final Target DELETE_TODO_ITEM = Target.the("DELETE_TODO_ITEM").locatedBy("(//button[@class='destroy'])[1]");


}
