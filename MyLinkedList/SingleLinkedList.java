package MyLinkedList;

import MyNode.*;

public class SingleLinkedList {
    private SingleNode head;

    public void add(SingleNode node){
        if(head == null){
            head = node;
        }else{
            node.setNext(head);
            head = node;
        }
    }

    public void printList(){
        if(head == null){
            System.out.println("The list is empty.");
            return;
        }
        SingleNode current = head;
        System.out.println("Single Linked List:");
        while(current != null){
            System.out.println(current.getElement().getName());
            current = current.getNext();
        }
    }

    public SingleNode getHead(){
        return head;
    }
    
}
