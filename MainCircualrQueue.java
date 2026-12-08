public class MainCircualrQueue {
    
    public static void main(String[] args) {
        CircualrQueue q = new CircualrQueue(7);
        

        // inserting elements
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);

        // displaying all elemnts
        System.out.println();
        System.out.println("displaying all elements in the queue");
        q.display();


        //deleting
        System.out.println();
        System.out.println("deleting ");
        System.out.println("deleted : "+ q.dequeue());
        System.out.println("deleted : "+ q.dequeue());

        System.out.println();
        System.out.println("displaying all elements");
        q.display();

        //inserting elements 
        System.out.println();
        System.out.println("inserting remaining elements ");
        q.enqueue(70);
        q.enqueue(80);


        // displaying all elements
        System.out.println();
        System.out.println("displaying all elements");
        q.display();
        
    }
}
