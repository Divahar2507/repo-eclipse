package queuelinkedlist;

public class MyQueue {
	
	Node front;
	Node rear;
	
	MyQueue() {
		front = null;
		rear = null;
		
	}
	
	
	public void enqueue(int data) {
		Node newNode = new Node(data);
		if(front == null) {
			front = newNode;
			rear = newNode;
		} else {
			rear.next = newNode;
			rear = newNode;
		}
		System.out.println("Enqueue value : " + data);
		
	}
	
	public void dequeue() {
		
		if(front == null) {
			System.out.println("Deletion not possible queue is empty");
			return;
		}
		
		int removed = front.data;
		front = front.next;
		
		if(front == null) {
			rear = null;
		}
		
		System.out.println("Dequeue value : " + removed);
		
		
	}
	public void display() {
		if(front == null) {
			System.out.println("Print not possible");
			return;
		}
		Node temp = front;
		while(temp != null) {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}
	
	public void peek() {
		if(front == null) {
			System.out.println("Front is null peek no value");
		} else {
			System.out.println("peek value : " + front.data);
		}
	}
	
	public void isEmpty() {
		if(front == null) {
			System.out.println("queue is empty");
		} else {
			System.out.println("queue is not empty");
		}
	}
	
	public static void main(String[] args) {
		MyQueue que = new MyQueue();
		que.enqueue(10);
		que.enqueue(20);
		que.enqueue(30);
		que.enqueue(40);
		que.enqueue(50);
		que.display();
		que.dequeue();
		que.display();
		que.dequeue();
		que.display();
		que.isEmpty();
		que.peek();
		que.dequeue();
		que.dequeue();
		que.dequeue();
		que.dequeue();
		que.dequeue();
	}
}
