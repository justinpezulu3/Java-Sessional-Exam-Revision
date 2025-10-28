package Question7CS3502024;

public class Card {
    private int cardNumber;
    private String cardSymbol;

    public Card(int cardNumber, String cardSymbol){
        this.cardNumber = cardNumber;
        this.cardSymbol = cardSymbol;
    }

    @Override
    public String toString(){
        return cardNumber + " of " + cardSymbol;
    }
}
