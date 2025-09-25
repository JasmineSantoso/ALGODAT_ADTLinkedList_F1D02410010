import Model.Flower;
import MyNode.*;
import MyLinkedList.*;

public class FlowerList {
    public static void main(String[] args){

        //Single Linked List
        SingleLinkedList Singly = new SingleLinkedList();
        Singly.add(new SingleNode(new Flower("Jasmine")));
        Singly.add(new SingleNode(new Flower("Primrose")));
        Singly.add(new SingleNode(new Flower("Hyacinth")));
        Singly.add(new SingleNode(new Flower("Peony")));
        Singly.add(new SingleNode(new Flower("Aster")));
        Singly.printList();

        System.out.println();

        //Double Liked List
        DoubleLinkedList Doubly = new DoubleLinkedList();
        Doubly.add(new DoubleNode(new Flower("Jasmine")));
        Doubly.add(new DoubleNode(new Flower("Primrose")));
        Doubly.add(new DoubleNode(new Flower("Hyacinth")));
        Doubly.add(new DoubleNode(new Flower("Peony")));
        Doubly.add(new DoubleNode(new Flower("Aster")));
        Doubly.printForward();
        Doubly.printBackward();

        System.out.println();

        //Circular Linked List
        CircularLinkedList Circ = new CircularLinkedList();
        Circ.add(new SingleNode(new Flower("Jasmine")));
        Circ.add(new SingleNode(new Flower("Primrose")));
        Circ.add(new SingleNode(new Flower("Hyacinth")));
        Circ.add(new SingleNode(new Flower("Peony")));
        Circ.add(new SingleNode(new Flower("Aster")));
        Circ.printList();

        System.out.println();

        // Sorted Linked List
        SortedLinkedList Sort = new SortedLinkedList();
        Sort.add(new SingleNode(new Flower("Jasmine")));
        Sort.add(new SingleNode(new Flower("Primrose")));
        Sort.add(new SingleNode(new Flower("Hyacinth")));
        Sort.add(new SingleNode(new Flower("Peony")));
        Sort.add(new SingleNode(new Flower("Aster")));
        Sort.printList();

        System.out.println();

        // Ordered Linked List
        OrderedLinkedList Order = new OrderedLinkedList();
        Order.add(new SingleNode(new Flower("Jasmine")));
        Order.add(new SingleNode(new Flower("Primrose")));
        Order.add(new SingleNode(new Flower("Hyacinth")));
        Order.add(new SingleNode(new Flower("Peony")));
        Order.add(new SingleNode(new Flower("Aster")));
        Order.printList();

    }
    
}
