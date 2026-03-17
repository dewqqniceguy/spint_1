import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int resurrections = 0;
        int step = 0;
        int sizeBoard = 5;
        int totalObjects = sizeBoard * sizeBoard - sizeBoard * 2;
        int difficultGame;
        Random random = new Random();
        int castleX = random.nextInt(sizeBoard) + 1;
        int castleY = 1;
        String castle = "\uD83C\uDFF0";
        String[][] board = new String[sizeBoard][sizeBoard];
        int numF, numS;
        Person person = new Person(sizeBoard);

        System.out.println("Играть? (Да/Нет) ");
        Scanner scanner = new Scanner(System.in);
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("да")) {
            for (int y = 0; y < sizeBoard; y++) {
                for (int x = 0; x < sizeBoard; x++) {
                    board[y][x] = "  ";
                }
            }

            board[castleY - 1][castleX - 1] = castle;

            int heartCount = 3;
            int monsterCount = totalObjects - heartCount;

            Monster[] arrMonster = new Monster[totalObjects + 1];
            int count = 0;
            Monster test;

            while (count < monsterCount) {
                test = random.nextBoolean() ? new Monster(sizeBoard) : new BigMonster(sizeBoard);
                if (board[test.getY()][test.getX()].equals("  ")) {
                    board[test.getY()][test.getX()] = test.getMonster();
                    arrMonster[count] = test;
                    count++;
                }
            }

            int heartsPlaced = 0;
            while (heartsPlaced < heartCount) {
                Heart heart = new Heart(sizeBoard);
                if (board[heart.getY()][heart.getX()].equals("  ")) {
                    board[heart.getY()][heart.getX()] = heart.getMonster();
                    arrMonster[count + heartsPlaced] = heart;
                    heartsPlaced++;
                }
            }

            System.out.println("Старт.");

            do {
                System.out.print("Сложность (1-5): ");
                difficultGame = scanner.nextInt();
            } while (difficultGame < 1 || difficultGame > 5);
            System.out.println("Сложность: " + difficultGame);

            while (!(castleX == person.getX() && castleY == person.getY())) {
                board[person.getY() - 1][person.getX() - 1] = person.getPerson();
                outputBoard(board, sizeBoard);

                if (person.getPersonLive() == 0 && resurrections < 1) {
                    System.out.println("Шанс на жизнь. Реши пример: ");
                    numF = random.nextInt(888) + 111;
                    numS = random.nextInt(888) + 111;
                    System.out.println(numF + " + " + numS + " = ?");
                    if (scanner.nextInt() == numF + numS) {
                        System.out.println("Верно!");
                        person.addLives();
                        resurrections++;
                        outputBoard(board, sizeBoard);
                    } else {
                        System.out.println("Проигрыш.");
                        break;
                    }
                }
                System.out.println("Ход (x y). Поз: (" + person.getX() + ", " + person.getY() + "). Жизни: " + person.getPersonLive());
                int x = scanner.nextInt();
                int y = scanner.nextInt();
                if (person.isMoveCorrect(x, y)) {
                    if (board[y - 1][x - 1].equals("  ")) {
                        board[person.getY() - 1][person.getX() - 1] = "  ";
                        person.move(x, y);
                        step++;
                        System.out.println("Ход принят. Шаг: " + step);
                    } else if (board[y - 1][x - 1].equals(castle)) {
                        step++;
                        System.out.println("Победа! Шагов: " + step);
                        break;
                    } else {
                        for (Monster monster : arrMonster) {
                            if (monster != null && monster.conflictPerson(x, y)) {
                                if (monster instanceof Heart) {
                                    Heart heart = (Heart) monster;
                                    person.addLives();
                                    System.out.println(heart.getCollectMessage() + "Всего: " + person.getPersonLive());
                                    board[person.getY() - 1][person.getX() - 1] = "  ";
                                    person.move(x, y);
                                    step++;
                                    System.out.println("Ход принят. Шаг: " + step);
                                } else if (monster.taskMonster(difficultGame)) {
                                    board[person.getY() - 1][person.getX() - 1] = "  ";
                                    person.move(x, y);
                                    step++;
                                    System.out.println("Ход принят. Шаг: " + step);
                                } else {
                                    person.reducingLives();

                                    step++;
                                    System.out.println("Ход принят. Шаг: " + step);
                                }
                                break;
                            }
                        }
                    }
                } else {
                    System.out.println("Неверный ход.");
                }
                if (person.getPersonLive() < 1 && resurrections > 0) {
                    System.out.println("Проигрыш.");
                    break;
                }
            }
        } else {
            System.out.println("До встречи! ");
        }
    }

    static void outputBoard(String[][] board, int sizeBoard) {
        String leftBlock = " | ";
        String rightBlock = " |";
        String wall = " + —— + —— + —— + —— + —— +  ";

        for (int y = 1; y <= sizeBoard; y++) {
            System.out.println(wall);
            for (int x = 1; x <= sizeBoard; x++) {
                System.out.print(leftBlock);
                System.out.print(board[y - 1][x - 1]);
            }
            System.out.println(rightBlock);
        }
        System.out.println(wall);
    }
}