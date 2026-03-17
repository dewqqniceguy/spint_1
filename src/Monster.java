import java.util.Random;
import java.util.Scanner;

public class Monster {
    Random random = new Random();
    private String monster = "мм";
    private int x;
    private int y;

    Monster(int sizeBoard) {
        this.x = random.nextInt(sizeBoard);
        this.y = random.nextInt(sizeBoard - 1);
    }

    public int getY() { return y; }
    public int getX() { return x; }
    public String getMonster() { return monster; }

    public boolean conflictPerson(int perX, int perY) {
        return perY - 1 == this.y && perX - 1 == this.x;
    }

    public boolean taskMonster(int difficultGame) {
        Scanner scanner = new Scanner(System.in);
        int numF, numS, numT;

        switch (difficultGame) {
            case 1:
                numF = random.nextInt(100);
                numS = random.nextInt(100);
                System.out.println("Ур. 1: " + numF + " + " + numS + " = ?");
                if (numF + numS == scanner.nextInt()) { System.out.println("Верно."); return true; }
                System.out.println("Нет. Ответ: " + (numF + numS));
                break;
            case 2:
                numF = random.nextInt(10);
                numS = random.nextInt(10);
                System.out.println("Ур. 2: " + numF + " * " + numS + " = ?");
                if (numF * numS == scanner.nextInt()) { System.out.println("Верно."); return true; }
                System.out.println("Нет. Ответ: " + (numF * numS));
                break;
            case 3:
                numF = random.nextInt(100);
                numS = random.nextInt(100);
                numT = random.nextInt(50);
                System.out.println("Ур. 3: " + numF + " + " + numS + " - " + numT + " = ?");
                if (numF + numS - numT == scanner.nextInt()) { System.out.println("Верно."); return true; }
                System.out.println("Нет. Ответ: " + (numF + numS - numT));
                break;
            case 4:
                numF = random.nextInt(20);
                numS = random.nextInt(20);
                numT = random.nextInt(20);
                System.out.println("Ур. 4: " + numF + " * " + numS + " + " + numT + " = ?");
                if (numF * numS + numT == scanner.nextInt()) { System.out.println("Верно."); return true; }
                System.out.println("Нет. Ответ: " + (numF * numS + numT));
                break;
            case 5:
                numF = random.nextInt(100);
                numS = random.nextInt(100);
                numT = random.nextInt(3);
                System.out.println("Ур. 5: (" + numF + " + " + numS + ") * " + numT + " = ?");
                if ((numF + numS) * numT == scanner.nextInt()) { System.out.println("Верно."); return true; }
                System.out.println("Нет. Ответ: " + ((numF + numS) * numT));
                break;
        }
        return false;
    }
}