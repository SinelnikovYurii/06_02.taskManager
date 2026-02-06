package org.example;


import org.example.Enums.State;
import org.example.Enums.Urgency;
import org.example.Utils.TaskManager;
import org.example.entity.MainTask;
import org.example.entity.SubTask;
import org.example.entity.Task;

import java.util.Collection;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {


        TaskManager taskManager = new TaskManager("New Task Manager");
        System.out.println(taskManager);

        System.out.println();
        taskManager.addTask(new MainTask("Task 2", "Description 2", Urgency.late_time, 30.0, 2, State.in_progress));
        taskManager.addTask(new MainTask("Task 1", "Description 1", Urgency.quickly, 10.0, 5, State.not_start));
        taskManager.addTask(new MainTask("Task 3", "Description 3", Urgency.middle_time, 60.0, 1, State.in_progress));

        System.out.println(taskManager);
        System.out.println();

        taskManager.addSubTask("Task 1", new SubTask("SubTask 1", "SubDescription 1",
                Urgency.middle_time, 60.0, 1, State.in_progress));
        taskManager.addSubTask("Task 1", new SubTask("SubTask 2", "SubDescription 2",
                Urgency.middle_time, 60.0, 1, State.finished));

        System.out.println(taskManager);
        System.out.println();

        taskManager.changeMainTaskState("Task 1", State.finished);
        System.out.println();

        taskManager.changeSubTaskState("Task 1","SubTask 1", State.finished);
        taskManager.changeMainTaskState("Task 1", State.finished);
        System.out.println();

        System.out.println(taskManager);



        System.out.println();
        System.out.println();
        taskManager.printTaskTree();

        System.out.println();
        Collections.sort(taskManager.getTasks());
        taskManager.printTaskTree();





    }




}