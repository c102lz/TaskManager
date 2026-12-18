import java.util.Scanner;
public class TaskManager {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        TaskStorage storage = new TaskStorage();
        boolean showAll = true;
        while(true){
            if(showAll){
                System.out.println(storage);
            } else {
                System.out.println(storage.getNext());
            }
            System.out.println("1.) Add a new item");
            System.out.println("2.) Change priority");
            System.out.println("3.) Extend due date");
            System.out.println("4.) Move due date up");
            System.out.println("5.) Remove an item");
            System.out.println("6.) Toggle show all");
            System.out.println("7.) rilind");
            System.out.println("Enter your choice below! (just type a number.)");
            int option = input.nextInt();
            input.nextLine();
            if(option == 1){
                System.out.println("Description: ");
                String description = input.nextLine();
                System.out.println("Month: ");
                int month = input.nextInt();
                System.out.println("Day:");
                int day = input.nextInt();
                System.out.println("Year:");
                int year = input.nextInt();
                System.out.println("Priority: ");
                int priority = input.nextInt();
                storage.addTask(description, priority, month, day, year);
            }
            else if(option == 2){
                System.out.println("Index: ");
                int index = input.nextInt();
                System.out.println("New priority: ");
                int priority = input.nextInt();
                storage.editTaskPriority(index, priority);
            }
            else if(option == 3){
                System.out.println("Index: ");
                int index = input.nextInt();
                System.out.println("Days to extend: ");
                int days = input.nextInt();
                storage.extendTaskDeadline(index, days);
            }
            else if(option == 4){
                System.out.println("Index: ");
                int index = input.nextInt();
                System.out.println("Days to move: ");
                int days = input.nextInt();
                storage.removeTimeTask(index, days);
            }
            else if(option == 5){
                System.out.println("Index: ");
                int index = input.nextInt();
                storage.removeTask(index);
            }
            else if(option == 6){
                showAll = !showAll;
            }
            else if(option == 7){
                System.out.println("rilind");
                System.out.println("rilind");
                System.out.println("rilind");
                System.out.println("rilind");
                System.out.println("rilind");
                System.out.println("rilind");
                System.out.println("rilind");
                System.out.println("rilind");
                System.out.println("rilind");
                System.out.println("rilind");
                System.out.println("rilind");
            }
        }
    }
}
