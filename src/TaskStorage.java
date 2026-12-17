import java.util.LinkedList;
public class TaskStorage {
    private LinkedList<Task> taskList;

    public TaskStorage(){
        taskList = new LinkedList<Task>();
    }

    public void addTask(String description, int priority, int month, int day, int year){
        DueDate date = new DueDate(month, day, year);
        Task task = new Task(description, priority, month, day, year);
        addSorted(task);
    }

    private void addSorted(Task task){
        int index = 0;
        while(index < taskList.size() && task.compareTo(taskList.get(index)) <= 0){
            index++;
        }
        taskList.add(index,task);
    }
    public void removeTask(int index){
        if(index >= 0 && index < taskList.size()){
            taskList.remove(index);
        }
    }

    public void editTaskPriority(int index, int newPriority){
        if(index >= 0 && index < taskList.size()){
            Task task = taskList.remove(index);
            task.setPriority(newPriority);
            addSorted(task);
        }
    }

    public void extendTaskDeadline(int index, int days){
        if(index >= 0 && index < taskList.size()){
            Task task = taskList.remove(index);
            task.extend(days);
        }
    }

    public void removeTimeTask(int index, int days){
        if(index >= 0 && index < taskList.size()){
            Task task = taskList.remove(index);
            task.removeTime(days);
            addSorted(task);
        }
    }

    public Task getNext(){
        if(taskList.size() == 0){
            return null;
        }
        return taskList.getFirst();
    }

    public String toString(){
        String result = "";
        for(int i = 0; i < taskList.size(); i++){
            result += taskList.get(i)+ "\n\n";
        }
        return result;
    }
}


/*
    Notes:
    The LinkedList will always have its elements sorted. When adding an element make sure it goes into a sorted position. If the deadline or priority  changes remove and re-add the element.


    For the toString method:
            return a string with each task separated by a blank line

*/