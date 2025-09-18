package com.ksourav940.util;

import com.ksourav940.data.Category;
import com.ksourav940.data.CurrentTasks;
import com.ksourav940.data.Task;
import com.ksourav940.data.TaskSatus;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FileUtil {

    public static final String PATH = "task-info.csv";

    public CurrentTasks getSavedTask() throws IOException {

        Path path = Paths.get(PATH);
        if(Files.notExists(path)){
            Files.createFile(path);
        }
        Map<String, Task> taskMap = Files.lines(path)
                .map(line -> line.split(","))
                .filter(tokenArray -> tokenArray.length == 5)
                .map(tokenArray -> new Task(
                        tokenArray[0],
                        new Category(tokenArray[1]),
                        "null".equals(tokenArray[2]) || tokenArray[2].isBlank() ? null : LocalDateTime.parse(tokenArray[2]),
                        "null".equals(tokenArray[3]) || tokenArray[3].isBlank() ? null : LocalDateTime.parse(tokenArray[3]),
                        TaskSatus.valueOf(tokenArray[4]))
                ).collect(Collectors.toMap(Task::getTaskName, Function.identity()));
        return new CurrentTasks(taskMap);
    }

    public void saveTasksToFile(CurrentTasks tasks) throws IOException {
        Path path = Paths.get(PATH);
        if(Files.notExists(path)){
            Files.createFile(path);
        }
        List<String> lines = tasks.getCurrentTask()
                .values()
                .stream()
                .map(Task::getCsvFormate)
                .toList();
        Files.write(path,lines);
    }
}
