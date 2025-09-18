package com.ksourav940;

import com.ksourav940.data.Category;
import com.ksourav940.data.CurrentTasks;
import com.ksourav940.data.Task;
import com.ksourav940.util.ArgUtil;
import com.ksourav940.util.Args;
import com.ksourav940.util.Commands;
import com.ksourav940.util.FileUtil;

import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {

        ArgUtil argUtil = new ArgUtil();
        Args arguments = argUtil.parseArgs(args);

        FileUtil fileUtil = new FileUtil();
        CurrentTasks currentTasks = fileUtil.getSavedTask();

        switch (arguments.getCommands()){
            case TASK_START ->{

                   Task task = new Task(arguments.getTaskName(), new Category(arguments.getCategoryName()));
                   currentTasks.startTask(task);
            }
            case TASK_STOP -> currentTasks.completeTask(arguments.getTaskName());

            case REPORT_TASKS -> {
                Map<String, Duration> taskRepost = currentTasks.getTaskReport();
                for(Map.Entry<String,Duration> entry : taskRepost.entrySet()){
                    System.out.println("Task : " +entry.getKey());
                    System.out.println("Duration : " +entry.getValue().toMinutes());
                }
            }
            case REPORT_CATEGORY -> {
                Map<String, Duration> categoryRepost = currentTasks.getCategoryReport();
                for(Map.Entry<String,Duration> entry : categoryRepost.entrySet()){
                    System.out.println("Category : " +entry.getKey());
                    System.out.println("Duration in Min : " +entry.getValue().toMinutes());
                }
            }

        };

        fileUtil.saveTasksToFile(currentTasks);





    }
}