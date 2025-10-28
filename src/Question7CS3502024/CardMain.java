package Question7CS3502024;

public class CardMain {
    public static void main(String[] args){
        Pile pp = new Pile();
        pp.printPile();
        System.out.println("Before shuffle: ");
        pp.printPile();
        System.out.println("\nAfter shuffle: ");
        pp.shuffle();
        pp.printPile();
    }
}
