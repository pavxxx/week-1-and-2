import java.util.*;
import java.util.concurrent.*;

public class pr2 {

    private ConcurrentHashMap<String, Integer> stock = new ConcurrentHashMap<>();
    private Map<String, Queue<Integer>> waitingList = new HashMap<>();

    public void addProduct(String productId, int count) {
        stock.put(productId, count);
        waitingList.put(productId, new LinkedList<>());
    }

    public int checkStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }

    public synchronized String purchaseItem(String productId, int userId) {

        int current = stock.get(productId);

        if (current > 0) {
            stock.put(productId, current - 1);
            return "Success. Remaining: " + (current - 1);
        }

        waitingList.get(productId).add(userId);
        return "Added to waiting list position: " +
                waitingList.get(productId).size();
    }

    public static void main(String[] args) {

        pr2 f = new pr2();

        f.addProduct("IPHONE15", 2);

        System.out.println(f.purchaseItem("IPHONE15", 101));
        System.out.println(f.purchaseItem("IPHONE15", 102));
        System.out.println(f.purchaseItem("IPHONE15", 103));
    }
}