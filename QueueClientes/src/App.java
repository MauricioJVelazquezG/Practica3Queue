public class App {
    public static void main(String[] args) {

        ArrayQueue<Customer> customerQueue = new ArrayQueue<>();

        customerQueue.offer(new Customer(1, "Ana"));
        customerQueue.offer(new Customer(2, "Luis"));
        customerQueue.offer(new Customer(3, "Maya"));
        customerQueue.offer(new Customer(4, "Juan"));
        customerQueue.offer(new Customer(5, "Sofia"));

        System.out.println("Lista original:");
        customerQueue.printQ();
        System.out.println("Elementos antes = " + customerQueue.size());

        customerQueue.reverse();

        System.out.println("Lista invertida:");
        customerQueue.printQ();
        System.out.println("Elementos después = " + customerQueue.size());
    }
}
