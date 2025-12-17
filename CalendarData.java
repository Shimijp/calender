
import java.util.HashMap;

public class CalendarData {
    private final HashMap<String, MyPriorityQueue<Task>> taskMap; //i used string as my key beacuse its easier to format date as string and its unique
    public CalendarData() {
        taskMap = new HashMap<>();
    }
    public MyPriorityQueue<Task> getTasksForDate(String date) {
        return taskMap.get(date);
    }
    public void addTask(int day, int month, int year, String content, int priority) {
        String date = String.format("%02d-%02d-%04d", day, month, year);
        Task task = new Task(content, priority);
        taskMap.putIfAbsent(date, new MyPriorityQueue<>(10));
        taskMap.get(date).add(task, task.getPriority());
    }
    public MyPriorityQueue<Task> getTasks(int day, int month, int year) {
        String date = String.format("%02d-%02d-%04d", day, month, year);
        return taskMap.get(date);
    }



}
