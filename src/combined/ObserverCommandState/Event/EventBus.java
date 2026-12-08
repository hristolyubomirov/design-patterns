package combined.ObserverCommandState.Event;

import java.util.ArrayList;
import java.util.List;

public class EventBus {

    List<HomeEventListener> listeners;

    public EventBus(){
        this.listeners = new ArrayList<>();

    }

    public void subscribe(HomeEventListener eventListener){
        listeners.add(eventListener);
    }

    public void unsubscribe(HomeEventListener eventListener){
        listeners.remove(eventListener);
    }

    public void publish(MotionDetectedEvent event){
        for(HomeEventListener listener: listeners){
            listener.onEvent(event);
        }
    }


}
