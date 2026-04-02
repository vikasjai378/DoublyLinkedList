package doublyLinkedListImpl;

import java.util.Scanner;

public class testDLL {

	public static void main(String[] args) {
		DoublyLinkedList dll = new DoublyLinkedList();
		Scanner sc=new Scanner(System.in);
		int choice;
		do {
			System.out.println("-----Menu----");
			System.out.println("1. Add data to Head");
			System.out.println("2. Add data to tail ");
			System.out.println("3. Add data to Position");
			System.out.println("4. Delete from Head(front)");
			System.out.println("5. Delete from tail(back)");
			System.out.println("6. Delete by position");
			System.out.println("7. Delet by value");
			System.out.println("8. Display Forward");
			System.out.println("9. Display Backward");
			System.out.println("10. Exit...");
			
			System.out.println("Enter Choice...");
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter data to add in Head");
				int data=new Scanner(System.in).nextInt();
				dll.addAtHead(data);
				
				break;
			case 2:
				System.out.println("Enter data to add in tail");
				dll.addAtTail(sc.nextInt());
				break;
			case 3:
				System.out.println("Enter data and Position");
				dll.addAtPosition(sc.nextInt(), sc.nextInt());
				break;
			case 4:
				System.out.println("Deleted from head");
				dll.deleteFromHead();
				break;
			case 5:
				System.out.println("Deleted form tail");
				dll.deleteFromTail();
				break;
			case 6:
				System.out.println("Enter Position to Delete by position");
				dll.deleteAtPosition(sc.nextInt());
				break;
			case 7:
				System.out.println("Enter value to delete by value");
				dll.deleteByValue(sc.nextInt());
				break;
			case 8:
				dll.displayForward();
				break;
			case 9:
				dll.displayBackward();
				break;
			case 10:
				System.out.println("Exiting....");
				break;
			default:
				System.out.println("Invalid Choice...");
			}
			
		}while(choice!=10);
	}
}
