package MyNode;

import Model.Flower;

public class SingleNode extends Node {
    private SingleNode next;

    public SingleNode(Flower flowerName){
        super(flowerName); // calling the constructor of the superclass (parent) Node
        this.next= null;
    }

    @Override
    public SingleNode getNext(){
        return next;
    }

    @Override
    public void setNext(Node next){
        this.next = (SingleNode) next;
    }

}
