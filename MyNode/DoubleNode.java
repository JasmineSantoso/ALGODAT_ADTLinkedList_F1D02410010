package MyNode;

import Model.Flower;

public class DoubleNode extends Node {
    private DoubleNode next;
    private DoubleNode prev;

    public DoubleNode(Flower flowerName){
        super(flowerName);
        this.next = null;
        this.prev = null;
    }

    @Override
    public DoubleNode getNext(){
        return next;
    }

    @Override
    public void setNext(Node next){
        this.next = (DoubleNode) next;
    }

    public DoubleNode getPrev(){
        return prev;
    }
    
    public void setPrev(DoubleNode prev){
        this.prev = prev;
    }
}
