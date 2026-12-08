public class MainQueueLL {
    

    public static void main(String[] args) {
        
        QueueLL queue = new QueueLL();

        // empty
        System.out.println("is empty");
        System.out.println(queue.isEmpty());

        // enqueue
        System.out.println();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        //displaying 
        System.out.println();
        System.out.println("display all elements");
        queue.display();
        System.out.println();
        System.out.println();

        //peek()
        System.out.println();
        System.out.println("peek()");
        System.out.println(queue.peek());


        // dequeue
        System.out.println();
        System.out.println("deleteing (Dequeue) ");
        System.out.println(queue.dequeue());

        // displaying
        System.out.println();
        System.out.println("display after delete");
        queue.display();
        System.out.println();
        System.out.println();

        // peek()

        System.out.println();
        System.out.println("peek() after dequeue ");
        System.out.println(queue.peek());

        //dequeue remaining 
        System.out.println();
        System.out.println("deleteing (Dequeue) remaning elements");
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());

        // is empty 
        System.out.println();
        System.out.println(" is Empty ?");
        System.out.println(queue.isEmpty());


    }
}
