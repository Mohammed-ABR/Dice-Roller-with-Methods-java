import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many time do you want to roll the dice?");
        int times = scanner.nextInt();

        for (int i = 1; i <= times; i++)
        {
            int result = DiceRoller.rollDice();

            System.out.println("Roll " + i + ": " + result);
        }

        scanner.close();
    }
}