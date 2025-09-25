package MyLinkedList;

import MyNode.*;

public class DoubleLinkedList {
    private DoubleNode head;
    private DoubleNode tail;


    public void add(DoubleNode node){
        if (head == null){
            head = node;
            tail = node;
        } else{
            tail.setNext(node);
            node.setPrev(tail);
            tail = node;
        }
    }


    public void printForward(){
        if(head == null){
            System.out.println("The list is empty.");
            return;
        }

        System.out.println("Double Linked List Forward:");
        DoubleNode current = head;
        while(current != null){
            System.out.println(current.getElement().getName());
            current = current.getNext();
        }
    }

    public void printBackward(){
        if(tail == null){
            System.out.println("The list is empty.");
            return;
        }

        System.out.println("Double Linked List Backward:");
        DoubleNode current = tail;
        while(current != null){
            System.out.println(current.getElement().getName());
            current = current.getPrev();
        }
    }

    public DoubleNode getHead(){return head;}
    public DoubleNode getTail(){return tail;}
    
}
