import java.util.ArrayList;
import java.util.Iterator;

public class MyPriorityQueue <T>  implements Iterable<T>{
    private  int n;
    private ArrayList<T> [] queue;

    public MyPriorityQueue(int n)
    {
        if(n <= 0 || n > 10)
        {
            n = 10;
        }
        this.n = n;
        this.queue = (ArrayList<T>[]) new ArrayList[n];
        for (int i = 0; i < n; i++) {
            queue[i] = new ArrayList<>();
        }
    }
    public void add(T item, int priority)
    {
        if(priority > n  || priority <= 0)
        {
            priority = n;
        }
        queue[priority-1].add(item);

    }

    public T poll()
    {
        T result = null;
        for(int i = 0; i < n ; i++)
        {
            //this gets the first element that is not empty witch means that the highest priority item
            if(!queue[i].isEmpty())
            {
                result = queue[i].get(0);
                queue[i].remove(0);
                return result;
            }
        }
        return result;
    }

    public boolean contains(T item)
    {
        //a linear search for the item in the queue
        for(ArrayList<T> list: queue)
        {
            if (list.contains(item)) return true;
        }
        return false;
    }
    public boolean remove(T item)
    {
        for (ArrayList<T> list : queue) {
            int index = list.indexOf(item);
            if (index != -1) {
                list.remove(index);
                return true;
            }
        }
        return false;
    }

    public int size()
    {
        int size = 0;
        for(ArrayList<T> list: queue)
        {
            size+= list.size();

        }
        return size;
    }
    public Iterator<T> iterator()
    {

        ArrayList<T> allItems = new ArrayList<>();
        Iterator<T> it;
        for(ArrayList<T> list: queue)
        {
            allItems.addAll(list);
        }
        it = allItems.iterator();
        return it;
    }






}
