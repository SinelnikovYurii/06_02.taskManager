package org.example.entity;

import org.example.Enums.State;
import org.example.Enums.Urgency;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MainTask extends Task {

    List<SubTask> subTasks;

    @Override
    public void setState(State state) {
        if(state != State.finished){
            super.setState(state);
        }else{
            if(!completeMainTask()){
                System.out.println("Одна из subTask не завершена");
            }
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        MainTask mainTask = (MainTask) o;
        return Objects.equals(subTasks, mainTask.subTasks);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), subTasks);
    }

    public boolean completeMainTask(){
        try{
            for(SubTask subTask : subTasks){
                if(subTask.getState() != State.finished){
                    return false;
                }
            }
        }catch(Exception e){
            return false;
        }
        super.setState(State.finished);
        return true;

    }

    public SubTask getSubTask(String name){
        for(SubTask subTask : subTasks){
            if(subTask.getTitle().equals(name)){
                return subTask;
            }
        }
        return null;
    }

    public MainTask(String title, String description, Urgency urgency) {
        super(title, description, urgency);
        this.subTasks = new ArrayList<SubTask>();
    }

    public MainTask(String title, String description, Urgency urgency, Double time, Integer priority, State state) {
        super(title, description, urgency, time, priority, state);
        this.subTasks = new ArrayList<SubTask>();
    }

    public MainTask(String title, String description, Urgency urgency, Double time, Integer priority, List<SubTask> temp) {
        super(title, description, urgency, time, priority);
        this.subTasks = temp;
    }


    @Override
    public String toString() {
        return "\nMainTask " + super.toString() +"\n{"  +
                "subTasks=" + subTasks +
                '}';
    }

    public List<SubTask> getSubTasks() {
        return subTasks;
    }

    public void setSubTasks(List<SubTask> subTasks) {
        this.subTasks = subTasks;
    }


    public boolean deleteTask(String taskName) {
        try{
            for (SubTask task : subTasks) {
                if(task.getTitle().equals(taskName)) {
                    subTasks.remove(task);
                    return true;
                }
            }

        }catch(Exception e){
            return false;
        }
        return false;
    }

    public boolean addSubTask(SubTask subtask) {
        try{
            subTasks.add(subtask);
        }catch(Exception e){
            return false;
        }
        return true;

    }






}
