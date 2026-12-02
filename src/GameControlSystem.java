import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class GameControlSystem {
    Manager manager = new Manager();
    Random guessesNumber = new Random();

    static ArrayList<String> historyMatches = new ArrayList<>();

    int attempts;
    int randomChoose;
    Scanner scanner = new Scanner(System.in);
    void Process(String difficult){
        switch (difficult){
            case "EASY":
                int guessNumber = guessesNumber.nextInt(101)  + 1;
                System.out.println("Робот загадал число у вас 10 попыток на отгадывание");
                attempts = 10;
                manager.Game(attempts,guessNumber,historyMatches);
                break;
            case  "MEDIUM":
                guessNumber = guessesNumber.nextInt(100)  + 1;
                System.out.println("Робот загадал число у вас 5 попыток на отгадывание");
                attempts = 5;
                manager.Game(attempts,guessNumber,historyMatches);
                break;
            case  "HARD":
                guessNumber = guessesNumber.nextInt(100)  + 1;
                System.out.println("Робот загадал число у вас 3 попытки на отгадывание");
                attempts = 3;
                manager.Game(attempts,guessNumber,historyMatches);
                break;
        }
    }

    void viewHistoryMacthes(){
        for (int i = 0; i < historyMatches.size(); i++) {
            System.out.println(historyMatches.get(i));
        }
    }
}
