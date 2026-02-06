package org.example.Utils;

import org.example.Enums.State;
import org.example.entity.MainTask;
import org.example.entity.SubTask;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TaskManager {

    private String TaskManagerName;
    private List<MainTask> tasks = new ArrayList<>();

    public void printTaskTree(){
        for (int i = 0; i < tasks.size(); i++) {
            MainTask mainTask = tasks.get(i);
            boolean isLastMain = (i == tasks.size() - 1);

            System.out.println((isLastMain ? "└── " : "├── ") + mainTask.getTitle() + "(" + mainTask.getState() + ")");

            List<SubTask> subTasks = mainTask.getSubTasks();
            for (int j = 0; j < subTasks.size(); j++) {
                SubTask subTask = subTasks.get(j);
                boolean isLastSub = (j == subTasks.size() - 1);

                String prefix = isLastMain ? "    " : "│   ";
                String branch = isLastSub ? "└── " : "├── ";
                System.out.println(prefix + branch + subTask.getTitle() + "(" + subTask.getState() + ")");
            }
        }
    }



    public boolean changeMainTaskState(String name, State newState ){
        try{
            for(MainTask task : tasks){
                if(task.getTitle().equals(name)){
                    task.setState(newState);
                    return true;
                }
            }
        }catch(Exception e){
            return false;
        }
        return false;
    }

    public boolean changeSubTaskState(String mainTaskName, String subTaskName, State newState ){
        try{
            for(MainTask task : tasks){
                if(task.getTitle().equals(mainTaskName)){
                    List<SubTask> tempSubs = task.getSubTasks();
                    for(SubTask subTask : tempSubs){
                        if(subTask.getTitle().equals(subTaskName)){
                            subTask.setState(newState);
                            return true;
                        }
                    }
                }
            }
        }catch(Exception e){
            return false;
        }
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TaskManager that = (TaskManager) o;
        return Objects.equals(TaskManagerName, that.TaskManagerName) && Objects.equals(tasks, that.tasks);
    }

    @Override
    public String toString() {
        return "TaskManager{" +
                "TaskManagerName='" + TaskManagerName + '\'' +
                ", tasks=" + tasks +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(TaskManagerName, tasks);
    }

    public boolean checkAllTasksCompleted() {
        for (MainTask task : tasks) {
            List<SubTask> subArr = task.getSubTasks();
            for (SubTask subTask : subArr) {
                if(subTask.getState() != State.finished){
                    System.out.println("Не готова задача - " + subTask.getTitle());
                    return false;
                }
            }
        }
        return true;
    }

    public boolean deleteTask(String taskName) {

        try{
            for (MainTask task : tasks) {
                if(task.getTitle().equals(taskName)) {
                    tasks.remove(task);
                    return true;
                }
            }

        }catch(Exception e){
            return false;
        }
        return false;
    }

    public boolean addSubTask(String MainTaskName, SubTask subTask){
        try{
            for (MainTask task : tasks) {
                if(task.getTitle().equals(MainTaskName)) {
                    task.addSubTask(subTask);
                    return true;
                }
            }
        }catch(Exception e){
            return false;
        }
        return false;


    }

    public boolean deleteSubTask(String MainTaskName,String SubTaskName){
        try{
            for (MainTask task : tasks) {
                if(task.getTitle().equals(MainTaskName)) {
                    task.deleteTask(SubTaskName);
                    return true;
                }
            }
        }catch(Exception e){
            return false;
        }
        return false;
    }

    public boolean addTask(MainTask task) {
        try{
            tasks.add(task);
        }catch(Exception e){
            return false;
        }
        return true;
    }


    public String getTaskManagerName() {
        return TaskManagerName;
    }

    public void setTaskManagerName(String taskManagerName) {
        TaskManagerName = taskManagerName;
    }

    public List<MainTask> getTasks() {
        return tasks;
    }

    public void setTasks(List<MainTask> tasks) {
        this.tasks = tasks;
    }

    public TaskManager(String taskManagerName) {
        TaskManagerName = taskManagerName;
    }

    public TaskManager(String taskManagerName, List<MainTask> tasks) {
        TaskManagerName = taskManagerName;
        this.tasks = tasks;
    }
}
