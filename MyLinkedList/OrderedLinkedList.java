package MyLinkedList;

import MyNode.*;

public class OrderedLinkedList {
    private SingleNode head;

    public void add(SingleNode node){
       node.setNext(head);
        head = node;
    }

    public void printList(){
        SingleNode current = head;
        System.out.println("The Ordered Linked List:");
        int index = 1;
        while(current != null){
            System.out.println(index + ". " + current.getElement().getName());
            current = current.getNext();
            index++;
        }
    }

     public SingleNode getHead(){ return head;}
    
}