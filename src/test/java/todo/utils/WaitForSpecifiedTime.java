package todo.utils;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.markers.CanBeSilent;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WaitForSpecifiedTime implements Task, CanBeSilent{

    private static final Logger logger = LoggerFactory.getLogger(WaitForSpecifiedTime.class);
    long timeInSeconds;
    private boolean isSilent =false;

    public WaitForSpecifiedTime(long timeInSeconds){
        this.timeInSeconds = timeInSeconds;
        this.isSilent =true;
    }


    @Override
    public <T extends Actor> void performAs(T actor){
        try{
            Thread.sleep(timeInSeconds*1000);
        }catch(InterruptedException e){
            logger.error("Exception in wait", e);
            Thread.currentThread().interrupt();
            Assert.fail("Exception in wait");
        }
    }

    public static  WaitForSpecifiedTime implicitWaitForSec( int timeInSeconds){
        return Instrumented.instanceOf(WaitForSpecifiedTime.class).withProperties(timeInSeconds);
    }

    @Override
    public boolean isSilent(){
        return isSilent;
    }

}
