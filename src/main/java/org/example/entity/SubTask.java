package org.example.entity;

import org.example.Enums.State;
import org.example.Enums.Urgency;

import java.util.List;

public class SubTask extends Task {



    public SubTask(String title, String description, Urgency urgency) {
        super(title, description, urgency);
    }

    public SubTask(String title, String description, Urgency urgency, Double time, Integer priority) {
        super(title, description, urgency, time, priority);
    }

    public SubTask(String title, String description, Urgency urgency, Double time, Integer priority, State state) {
        super(title, description, urgency, time, priority, state);
    }
}
