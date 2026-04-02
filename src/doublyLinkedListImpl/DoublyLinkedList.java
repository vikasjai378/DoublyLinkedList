package doublyLinkedListImpl;

public class DoublyLinkedList {

	Node tail;
	Node head;
	
	public void addAtTail(int data) {
		Node newNode = new Node(data);
		
		if(head==null) {
			head=tail=newNode;
			return;
		}
		tail.next=newNode;
		newNode.prev=tail;
		tail=newNode;
	}
	
	public void addAtHead(int data) {
		Node newNode = new Node(data);
		
		if(head==null) {
			head = tail=newNode;;
			return;
		}
		newNode.next=head;
		head.prev=newNode;
		head = newNode;
	}
	
	public void addAtPosition(int data, int position) {
		Node newNode=new Node(data);
		
		if(position==0) {
			addAtHead(data);
			return;
		}else {
			Node current=head;
			for(int i=0; i<position-1; i++) {
				current=current.next;
			}
			newNode.next=current.next;
			newNode.prev=current;
			current.next.prev=newNode;
			current.next=newNode;
			
		}
	}
	
	public void deleteFromHead() {
		if (head == null) {
		    System.out.println("Nothing to delete");
		    return;
		}
		head = head.next;
		if (head != null) {
		    head.prev = null;
		} else {
		    tail = null; // list empty ho gayi
		}

	}
	
	public void deleteFromTail() {
		if (tail == null) {
		    System.out.println("Nothing To delete");
		    return;
		}
		tail = tail.prev;
		if (tail != null) {
		    tail.next = null;
		} else {
		    head = null; // list empty ho gayi
		}

	}
	public void deleteAtPosition(int position) {
		if(position==0) {
			deleteFromHead();
			return;
		}else {
			Node current=head;
			for(int i=0; i<position-1 && current!=null; i++) {
				current= current.next;
			}
			if(current==null) {
				System.out.println("Invalid Position");
				return;
			}
			if(current.next!=null) {
				current.next.prev=current.prev;
				
			}
			if(current.prev!=null) {
				current.prev.next=current.next;
			}
			
		}
	}
	
	public void deleteByValue(int value) {
		if(head.data==value) {
			deleteFromHead();
		}else if(tail.data==value){
			deleteFromTail();
		}else {
			Node current=head;
			while(current!=null && current.data!=value) {
				current=current.next;
			}
			if(current==null) {
				System.out.println("Invalid Position");
				return;
			}
			if(current.next!=null) {
				current.next.prev=current.prev;
				
			}
			if(current.prev!=null) {
				current.prev.next=current.next;
			}
			
		}
	}
	
	//DisplayForward
	public void displayForward() {
		Node current =head;
		System.out.println("Doubly Linked List in forward Direction");
		while(current!=null) {
			System.out.print(current.data+" ");
			current=current.next;
		}
		System.out.println();
	}
	
	//Displaybackward
	public void displayBackward() {
		Node current = tail;
		System.out.println("Doubly Linked List in Backward Direction");
		while(current!=null) {
			System.out.print(current.data+" ");
			current=current.prev;
		}
		System.out.println();
	}
	
	
}
