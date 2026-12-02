import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choose;
        int randomChoose;
        GameControlSystem gameMain = new GameControlSystem();
        do {
            System.out.println("Добро пожаловать в игру угадывание чисел");
            System.out.println("1 - Начать игру");
            System.out.println("2 - Посмотреть историю игр");
            System.out.println("3 - Выход");
            choose = scanner.nextInt();
            scanner.nextLine();
            switch (choose){
                case 1:
                    System.out.println("Выберите сложность:");
                    System.out.println("EASY ; MEDIUM ; HARD");
                    String difficultChoose = scanner.nextLine().toUpperCase();
                    System.out.println("Угадайте число от 0 до 100");
                    gameMain.Process(difficultChoose);
                    break;
                case 2:
                    gameMain.viewHistoryMacthes();
            }

        }while (true);
    }
}