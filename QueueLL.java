public class QueueLL {
    NodeLL front;
    NodeLL rear;

    public QueueLL()
    {
        front = null;
        rear = null;
    }


    // is empty
    public boolean isEmpty()
    {
        return front == null;
    }

    // enqueue
    public void enqueue(int value)
    {
        // create a new node
        NodeLL newNode = new NodeLL(value);
        
        //check if the queue is empty

        if(isEmpty())
        {
            front = newNode;
            rear = newNode;
        }

        // queue already as nodes
        else
        {
            rear.next = newNode;
            rear = newNode;
        }

        System.out.println(value + " value inserted");
    }

    // Dequeu
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("the queue is empty");
            return -1;
        }

        // stoore deleted value
        int data = front.data;

        // move front
        front = front.next;

        //if queue become empty , rear also become null
        if(front == null)
        {
            rear = null;
        }
        return data;
    }
    
    // peek() / front()
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;
        }
        return front.data;
    }

    //display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return;
        }

        NodeLL temp = front;

        while(temp != null)
        {
            System.out.print(temp.data);

            if(temp.next != null)
            {
                System.out.print("-->");
            }
            temp = temp.next;
        }
    }
    
}
