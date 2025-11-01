package todo.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.*;


public class UtilityQuestions {


    public static Question<Boolean> compareValues(String actual, String expected){
        return actor -> {
            Boolean isTextValidated = null;
            if(actual.equals(expected)){
                isTextValidated = true;
            }
            return isTextValidated;
        };
    }

    public static Question<Boolean> compareValues(double actual, double expected){
        return actor -> {
            Boolean isValidated = null;
            if(actual==(expected)){
                isValidated = true;
            }
            return isValidated;
        };
    }


    public static Question<Boolean> compareValues(long actual, long expected){
        return actor -> {
            Boolean isValidated = null;
            if(actual==(expected)){
                isValidated = true;
            }
            return isValidated;
        };
    } public static Question<Boolean> compareGivenData(Boolean actual, Boolean expected){
        return actor -> actual.equals(expected);
    }

    public static Question<Boolean> compareBoolean(Boolean actual, Boolean expected){
        return actor -> actual.equals(expected);
    }


    public static String getAttributeValue(Target target, Actor actor){
        String value;
        value= target.resolveFor(actor).getTextValue();
        return value;
    }
}
