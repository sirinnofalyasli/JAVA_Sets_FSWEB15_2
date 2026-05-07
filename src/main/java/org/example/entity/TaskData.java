package org.example.entity;

import java.util.HashSet;
import java.util.Set;

public class TaskData {
    private Set<Task> annsTasks;
    private Set<Task> bobsTasks;
    private Set<Task> carolsTasks;
    private Set<Task> unassignedTasks;

    public Set<Task> getAnnsTasks() {
        return annsTasks;
    }
    public Set<Task> getBobsTasks() {
        return bobsTasks;
    }
    public Set<Task> getCarolsTasks() {
        return carolsTasks;
    }
    public Set<Task> getUnassignedTasks() {
        return unassignedTasks;
    }

    public TaskData(Set<Task> annsTasks, Set<Task> bobsTasks,
                    Set<Task> carolsTasks, Set<Task> unassignedTasks) {
            this.annsTasks = annsTasks;
            this.bobsTasks = bobsTasks;
            this.carolsTasks = carolsTasks;
            this.unassignedTasks = unassignedTasks;
    }

    public Set<Task> getTasks(String person){
        if(person.equals("carol")){
            return this.carolsTasks;
        } else if(person.equals("bob")){
            return this.bobsTasks;
        } else if(person.equals("ann")){
            return this.annsTasks;
        } else if (person.equals("unassigned")){
            return this.unassignedTasks;
        } else if(person.equals("all")){
            Set<Task> allTasks = new HashSet<Task>();
            allTasks.addAll(this.carolsTasks);
            allTasks.addAll(this.bobsTasks);
            allTasks.addAll(this.annsTasks);
            allTasks.addAll(this.unassignedTasks);
            return allTasks;
        }
        return null;
    }
    public Set<Task> getUnion(Set<Task> task1, Set<Task> task2){
        Set<Task> toplam = new HashSet<>();
        toplam.addAll(task1);
        toplam.addAll(task2);
        return toplam;
    }
    public Set<Task> getIntersection(Set<Task> task1, Set<Task> task2){
        Set<Task> kesisim = new HashSet<>();
        for(Task t : task1){
            if(task2.contains(t)){
                kesisim.add(t);
            }
        }
        return kesisim;
    }
    public Set<Task> getDifferences(Set<Task> task1, Set<Task> task2){
        Set<Task> difference = new HashSet<>();
        for(Task t : task1){
            if(!(task2.contains(t))){
                difference.add(t);
            }
        }
        return difference;
    }
}
