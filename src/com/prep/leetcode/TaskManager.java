package com.prep.leetcode;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class TaskManager {
    class Task{
        int userId;
        int taskId;
        int priority;

        Task(int userId,int taskId,int priority){
            this.userId = userId;
            this.taskId = taskId;
            this.priority = priority;
        }
    }
       
    private Map<Integer, Task> taskMap;
    private PriorityQueue<Task> maxHeap;
    
    

    public TaskManager(List<List<Integer>> tasks) {
        taskMap = new HashMap<>();
        maxHeap = new PriorityQueue<>(
            (a,b)->{
            	if(a.priority != b.priority) {
            		return b.priority - a.priority;
            	}
            	return b.taskId - a.taskId;
            });
        
        for(List<Integer> list:tasks) {
        	Task task = new Task(list.get(0),list.get(1),list.get(2));
        	taskMap.put(list.get(0), task);
        	maxHeap.offer(task);
        }
        return ;
    }
    
    public void add(int userId, int taskId, int priority) {
        Task task = new Task(userId, taskId, priority);
        taskMap.put(userId, task);
        maxHeap.offer(task);
    }
    
    public void edit(int taskId, int newPriority) {
        Task oldTask = taskMap.get(taskId);
        if(oldTask != null) {
        	Task newTask = new Task(oldTask.userId, taskId, newPriority);
        	taskMap.put(taskId, newTask);
        	maxHeap.offer(newTask);
        	
        }
        
        
    }
    
    public void rmv(int taskId) {
    	taskMap.remove(taskId);
    }
    
    public int execTop() {
    	while (!maxHeap.isEmpty()) {
    		Task top = maxHeap.poll();
    		Task current = taskMap.get(top.taskId);
            if (current != null && current.priority == top.priority) {
                taskMap.remove(top.taskId); // remove executed task
                return top.userId;
            }
    	}
    	return -1;
        
    }
}

/**
 * Your TaskManager object will be instantiated and called as such:
 * TaskManager obj = new TaskManager(tasks);
 * obj.add(userId,taskId,priority);
 * obj.edit(taskId,newPriority);
 * obj.rmv(taskId);
 * int param_4 = obj.execTop();
 */
