package java101;

class Queue {

    private int pt = -1;
    private int[] que = new int[10];

    public void enqueue(int x) {
        if (pt == que.length - 1) {
            System.out.println("Queue is full");
            return;
        }

        pt = pt + 1;
        que[pt] = x;
    }

    public void dequeue() {
        if (pt == -1) {
            System.out.println("Queue is empty");
            return;
        }

        for (int i = 1; i <= pt; i++) {
            que[i - 1] = que[i];
        }

        pt = pt - 1;
    }

    public int front() {
        if (pt == -1) {
            System.out.println("Queue is empty");
            return -1;
        }

        return que[0];
    }

    public int rear() {
        if (pt == -1) {
            System.out.println("Queue is empty");
            return -1;
        }

        return que[pt];
    }
}

public class AccessSpecifiers {

    public static void main(String[] args) {

        Queue q = new Queue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.front());

        q.dequeue();

        System.out.println(q.front());
        System.out.println(q.rear());
    }
}
