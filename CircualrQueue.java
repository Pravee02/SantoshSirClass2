// circualr queue using array 
// approach:
// 1 . one array location is always left empt -- sacrifice 
// because : to avoid ambiguty of empty or full
// 2. front points to empty location before the first elemtn ( front = 0)
// 3. rear points to the last inserted element
// empty condtion : rear == front
// full condition : (rear + 1)% size == front
// because one location is always empty , an array of size N can only stores N-1 elements 
// time complexit : enqueue -- O(1) , dequeue -- O(1)
// space cmplexit : O(n)



public class CircualrQueue {
    
    int size;
    int front;
    int rear;
    int[] queue;

    //construuctor create a circualr queue
    // inititaly : front = 0, rear = 0
    //queues empty becasue front == rear;

    public CircualrQueue(int size)
    {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = 0;

    }


    // check if the queue is full
    // queue become full when the next posn of rear become front
    public boolean isFull()
    {
        return (rear + 1) % size == front;
    }

    // check if empty
    //queue is empty when front == rear

    public boolean isEmpty()
    {
        return front == rear;
    }


    // insert eleemtn -- enqueue
    //steps:
    // 1 . check if queue is full
    // 2. move rear one step
    // 3 . insert element

    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("queue is full");
            return;
        }

            rear = (rear + 1) % size;

            queue[rear] = value;
    }

    // remove element --  dequeue
    // steps:
    // 1 . check if empty
    // 2 . move front one step
    // 3 . return removed elemet

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("queue is emmpty");
            return -1;
        }

        front = (front + 1) % size;
        return queue[front];
    }

    // return first element
    public int peek()
    {

        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;
        }
        return queue[(front + 1) % size];
    }

    // display

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");   
            return;
        }

        int i = (front + 1) % size;
        
        do
        {

            System.out.println(queue[i] + " "); 
            i = (i + 1) % size;
        }
        while(i != (rear + 1) % size);
        System.out.println();
    }
    
}
