import java.util.Scanner;
import java.util.Random;

public class DiceRoller
{
    public static int rollDice()
    {
        Random rand = new Random();
        return rand.nextInt(6) + 1;
    }
}