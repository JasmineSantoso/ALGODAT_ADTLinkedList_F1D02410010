package MyLinkedList;

import MyNode.*;
import Model.Flower;


public class SortedLinkedList {
    private SingleNode head;

    public void add(SingleNode node){
        Flower newFlower = node.getElement();

        if(head == null || newFlower.getName().compareTo(head.getElement().getName()) < 0){
            node.setNext(head);
            head = node;
        }else{
            SingleNode current = head;
            while(current.getNext() != null &&
                 current.getNext().getElement().getName().compareTo(newFlower.getName()) < 0){
                current = current.getNext();
            }
            node.setNext(current.getNext());
            current.setNext(node);
        }
    }

    public void printList(){
        SingleNode current = head;
        System.out.println("Sorted Linked List:");
        while(current != null){
            System.out.println(current.getElement().getName());
            current = current.getNext();
        }
    }

    public SingleNode getHead(){return head;}
}
