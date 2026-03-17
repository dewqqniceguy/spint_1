import java.util.Random;
import java.util.Scanner;

public class BigMonster extends Monster {
    private String bigMonster = "БМ";
    private final String[][] geoQuestions = {
            {"Столица Франции?", "Париж"},
            {"Самый большой океан?", "Тихий"},
            {"Столица России?", "Москва"},
            {"Самая длинная река?", "Амазонка"},
            {"Столица Японии?", "Токио"},
            {"Континент Египта?", "Африка"},
            {"Столица США?", "Вашингтон"},
            {"Самая высокая гора?", "Эверест"}
    };

    BigMonster(int sizeBoard) { super(sizeBoard); }
    public String getMonster() { return bigMonster; }

    @Override
    public boolean taskMonster(int difficultGame) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Гео-викторина. Нужно 3 верных ответа.");

        int correct = 0;
        int asked = 0;

        while (correct < 3 && asked < 5) {
            int q = random.nextInt(geoQuestions.length);
            System.out.println("Вопрос: " + geoQuestions[q][0]);
            String ans = scanner.nextLine();

            if (ans.equalsIgnoreCase(geoQuestions[q][1])) {
                System.out.println("Верно!");
                correct++;
            } else {
                System.out.println("Нет. Это: " + geoQuestions[q][1]);
            }
            asked++;
        }

        if (correct >= 3) { System.out.println("Прошел.");
            return true; }
        System.out.println("Провал.");
        return false;
    }
}