package MyNode;

import Model.Flower;

public abstract class Node {
    private Flower flowerName;


    public Node(Flower flowerName){
        this.flowerName = flowerName;
    }

    public Flower getElement(){
        return flowerName;
    }

    public void setElement(Flower flowerName){
        this.flowerName = flowerName;
    }

    public abstract Node getNext();
    public abstract void setNext(Node next);

}