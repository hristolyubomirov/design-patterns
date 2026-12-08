package combined.ObserverCommandState.Event;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.*;

import static java.time.LocalTime.now;

public class MotionSensor {

    private final EventBus eventBus;

    public MotionSensor(EventBus eventBus){
        this.eventBus = eventBus;

    }

    public void detectsMotion(){

 eventBus.publish(new MotionDetectedEvent());
 System.out.println(String.format("New motion detected at: %s", LocalDateTime.now()));

    }

}
