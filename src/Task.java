public class Task implements Comparable<Task>{
    private String description;
    private int priority;
    private DueDate deadline;

    public Task(String description, int priority, int month, int day, int year){

    }

    public void extend(int days){

    }

    public void removeTime(int days){

    }

    public void setPriority(int priority){

    }

    public int getPriority(){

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

