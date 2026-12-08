package combined.ObserverCommandState.Event;

import java.time.LocalDateTime;

public class MotionDetectedEvent {
    LocalDateTime occurTime;

    public MotionDetectedEvent(){
        this.occurTime = LocalDateTime.now();
    }
}
