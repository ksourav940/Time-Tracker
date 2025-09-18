package com.ksourav940.data;

import java.time.Duration;
import java.time.LocalDateTime;

public class Task {

    private String taskName;
    private Category category;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private TaskSatus taskSatus;

    public Task() {
    }

    public Task(String taskName, Category category) {
        this.taskName = taskName;
        this.category = category;
        this.startTime = LocalDateTime.now();
        this.taskSatus = TaskSatus.IN_PROGRESS;
    }

    public Task(String taskName, Category category, LocalDateTime startTime, LocalDateTime endTime, TaskSatus taskSatus) {
        this.taskName = taskName;
        this.category = category;
        this.startTime = startTime;
        this.endTime = endTime;
        this.taskSatus = taskSatus;
    }

    public TaskSatus getTaskSatus() {
        return taskSatus;
    }

    public void setTaskSatus(TaskSatus taskSatus) {
        this.taskSatus = taskSatus;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Duration getTaskDuration(){
        if(this.getEndTime() == null){
            return null;
        }
        return Duration.between(this.getStartTime(),this.getEndTime());
    }

    @Override
    public String toString() {
        return "Task{" +
                "taskName='" + taskName + '\'' +
                ", category=" + category +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", taskSatus=" + taskSatus +
                '}';
    }

    public String getCsvFormate(){
        return  taskName + "," +
                 category.getName() + "," +
                 startTime + "," +
                 endTime + "," +
                 taskSatus ;
    }
}
