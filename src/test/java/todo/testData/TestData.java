package todo.testData;

public enum TestData {
    TODO_ITEM1("Wash Car"),
    TODO_ITEM2("Clean Fish tanks"),
    TODO_ITEM3("Repair Bicycle");


    private String testData;

    TestData(String testData) {
        this.testData = testData;
    }

    public String getTestData(){
        return testData;
    }
}
