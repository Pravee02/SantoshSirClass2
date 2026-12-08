public class DEQueueArray {
    
    int front;
    int rear;
    int size;
    int[] deque;


    // constructor

    public DEQueueArray(int size)
    {
        this.size = size;
        deque = new int[size];

        front = -1;
        rear = -1;
    }

    // insert from front

    public void insertFront(int value)
    {
        // check overflow
        if((front == 0 && rear == -1) || (front == rear + 1))
        {
            System.out.println("DEqueue overlofw");
            return;
        }

        //empty dequeue
        if(front == -1)
        {
            front = rear = 0;
        }

        //circualr movement
        else if(front == 0)
        {
            front = size-1;
        }

        //move front backward
       else
       {
            front--;
       }

       // insert element
       deque[front] = value;
    }

    // insert from rear

    public void insertRear(int value)
    {

        // check overflow
        if((front == 0 && rear == -1) || (front == rear + 1))
        {
            System.out.println("DEqueue overlofw");
            return;
        }


        if(front == -1)
        {
            front = rear = 0;
        }

        // circualr movement
        else if(rear == size -1)
        {
            rear =  0;
        }

        //move rear farward
        else
        {
            rear++;
        }

        //insert element
        deque[rear] = value;
    }

    // delete from front

    public int deleteFront()
    {

        // underflow
        if(front == -1)
        {
            System.out.println("deque underflow");
            return -1;
        }
        int value = deque[front];
        
        //single element
        if(front == rear)
        {
            front = rear-1;
        }

        // circualr movment
        else if(front == size - 1)
        {
            front = 0;
        }

        // move front
        else
        {
            front++;
        }
        return value;
    }

    // delete from rear
    public int deleteRear()
    {
        // underflow
        if(rear == -1)
        {
            System.out.println("underflow");
            return -1;
        }
        int value = deque[rear];

        //single elemet
        if(front == rear)
        {
            front = rear = -1;
        }

        // circualr moveement
        else if(rear == 0)
        {
            rear = size = -1;
        }

        // move rear
        else{
            rear--;
        }
        return value;
    }

    // display
    public void display()
    {
        if(front == -1)
        {
            System.out.println("DEqueue is empty");
            return ;
        }
        System.out.println("DEque: ");
        int i = front;
        while(true)
        {
            System.out.println(deque[i] + " ");
            if(i == rear)
            {
                break;
            }
            i = (i+1) % size;
        }
    }
}
