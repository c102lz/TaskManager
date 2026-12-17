public class Task implements Comparable<Task>{
    private String description;
    private int priority;
    private DueDate deadline;

    public Task(String description, int priority, int month, int day, int year){
        this.description = description;
        this.priority = priority;
        this.deadline = month;
    }

    public void extend(int days){
        deadline.extend(days);
    }

    public void removeTime(int days){
        deadline.removeTime(days);
    }

    public void setPriority(int priority){
        this.priority = priority;
    }

    public int getPriority(){
        return priority;
    }

    public int compareTo(Task other){

    }

    public String toString(){

    }
}
/*
Notes:
A task is greater based on its priority. In the event that two Tasks have the same priority, use the deadlines to compare them.

toString will result in
TaskName: priority
Due: deadline


Major: 300
Due: 12/16/2026
*/

