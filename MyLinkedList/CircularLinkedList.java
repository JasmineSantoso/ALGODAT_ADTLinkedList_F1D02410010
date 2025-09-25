package MyLinkedList;

import MyNode.*;

public class CircularLinkedList {
    private SingleNode head;
    private SingleNode tail;

    public void add(SingleNode node){
        if(head == null){
            head = node;
            tail = node;
            tail.setNext(head);
        } else {
            tail.setNext(node);
            tail = node;
            tail.setNext(head);
        }
    }

    public void printList(){
        if(head == null){
            System.out.println("The list is empty.");
            return;
        }
        SingleNode current = head;
        System.out.println("The Circular Linked List: ");
        do {
            System.out.println(current.getElement().getName());
            current = current.getNext();
        }while(current != head);
    }
    
    public SingleNode getHead(){return head;}
    
}