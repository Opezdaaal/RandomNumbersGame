import java.util.ArrayList;
import java.util.Scanner;

public class Manager {
    static int idGame = 0;
    void Game(int attempts, int guessNumber, ArrayList<String> historyMatches){
        Scanner scanner = new Scanner(System.in);
        int randomChoose = 0;
        do {
            if (attempts > 0){
                randomChoose = scanner.nextInt();
            } else {
                System.out.println("Вы проиграли");
                idGame += 1;
                historyMatches.add("Айди игры: " +idGame+" Поражение! Загаданное число - " + guessNumber);
                break;
            }
            if (randomChoose < guessNumber){
                System.out.println("Неправильно загаданное число больше чем: " + randomChoose);
                attempts -= 1;
            } else if (randomChoose > guessNumber) {
                System.out.println("Неправильно загаданное число меньше чем: " + randomChoose);

                attempts -= 1;
            } else if (randomChoose == guessNumber) {
                System.out.println("Победа!");
                idGame += 1;
                historyMatches.add("Айди игры: " +idGame+" Победа! Загаданное число - " + guessNumber);
                break;
            }
        }while (attempts >= 0);
    }
}
