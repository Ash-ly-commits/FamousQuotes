package com.pluralsight;
import java.util.*;

public class FamousQuotes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] quotes = {"'Hope is a discipline'- Mariame Kaba",
                "'No one will ever know the violence it took to become this gentle'- Ralph Waldo Emerson",
                "'In three words I can sum up everything I've learned about life: it goes on'- Robert Frost",
                "'To live is the rarest thing in the world. Most people exist, that is all.'- Oscar Wilde",
                "'We accept the love we think we deserve.'- Stephen Chbosky",
                "'I fell in love the way you fall asleep: slowly, and then all at once,'- John Green",
                "'Life is what happens to us while we are making other plans.'- Allen Saunders",
                "'It is never too late to be what you might have been.'- George Eliot",
                "'Life isn't about finding yourself. Life is about creating yourself.'- George Bernard Shaw",
                "'Folks are usually about as happy as they make their minds up to be.'- Abraham Lincoln"};
        try {
            System.out.println("Select a number between 1 and 10: ");
            int selection = scanner.nextInt();
            System.out.println(quotes[selection]);
        }
        catch (Exception e){
            System.out.println("Your input is out of range!");
            e.printStackTrace();
        }
    }
}

