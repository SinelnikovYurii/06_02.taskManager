package org.example.entity;

import org.example.Enums.State;
import org.example.Enums.Urgency;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Task implements Comparable<Task> {

    private String title;
    private String description;
    private Urgency urgency;
    private Double time;
    private Integer priority;
    private State state;


    @Override
    public int compareTo(Task task2) {
        if (task2 == null) {
            throw new NullPointerException("null Task");
        }
        int stateComparison = this.state.compareTo(task2.state);
        if (stateComparison != 0) {
            return stateComparison *-1;
        }
        int urgencyComparison = this.urgency.compareTo(task2.urgency);
        if (urgencyComparison != 0) {
            return urgencyComparison;
        }
        int priorityComparison = Integer.compare(task2.priority, this.priority);
        if (priorityComparison != 0) {
            return priorityComparison;
        }

        return this.title.compareTo(task2.title);

    }

    @Override
    public String toString() {
        return "Task{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", urgency=" + urgency +
                ", time=" + time +
                ", priority=" + priority +
                ", state=" + state +
                '}';
    }



    public Task(String title, String description, Urgency urgency, Double time, Integer priority, State state) {
        this.title = title;
        this.description = description;
        this.urgency = urgency;
        this.time = time;
        this.priority = priority;
        this.state = state;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return Objects.equals(title, task.title) && Objects.equals(description, task.description) && urgency == task.urgency && Objects.equals(time, task.time) && Objects.equals(priority, task.priority);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, description, urgency, time, priority, state);
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Urgency getUrgency() {
        return urgency;
    }

    public void setUrgency(Urgency urgency) {
        this.urgency = urgency;
    }

    public Double getTime() {
        return time;
    }

    public void setTime(Double time) {
        this.time = time;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }



    public Task(String title, String description, Urgency urgency) {
        this.title = title;
        this.description = description;
        this.urgency = urgency;
    }

    public Task(String title, String description, Urgency urgency, Double time, Integer priority) {
        this.title = title;
        this.description = description;
        this.urgency = urgency;
        this.time = time;
        this.priority = priority;

    }
}
