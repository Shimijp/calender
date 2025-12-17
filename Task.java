
public class Task implements Comparable<Task> {
    private String content; //
    private int priority;

    public Task(String content, int priority) {
        this.content = content;
        this.priority = priority;
    }

    public String getContent() {
        return content;
    }

    public int getPriority() {
        return priority;
    }

    public void setContent(String content) {
        this.content = content;
    }
    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {
        // so it will show a bullet point before the content, I hope you like it
        return "• " +content;
    }

    @Override
    //kinda took this idea from strcmp in c
    public int compareTo(Task o) {
        if (o == null) {
            return 1;
        }
        return this.priority - o.priority;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Task task = (Task) obj;
        return priority == task.priority && content.equals(task.content);
    }
}
