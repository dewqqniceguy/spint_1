import java.util.Random;
import java.util.Scanner;

public class Fain {
    public static void main(String[] args) {
        int resurrections = 0;
        int step = 0;
        int personX;
        int personY;
        int personLive = 3;
        int sizeBoard = 5;
        int countMonster = sizeBoard * sizeBoard - sizeBoard - 1;
        int difficultGame;
        Random random = new Random();
        int castleX = random.nextInt(sizeBoard) + 1;
        int castleY = 1;
        personX = random.nextInt(sizeBoard) + 1;
        personY = sizeBoard;

        String person = "\uD83E\uDD21";
        String monster = "\uD83D\uDC69\u200D\uD83C\uDFEB";
        String castle = "\uD83C\uDFF0";
        String[][] board = new String[sizeBoard][sizeBoard];
        int numF;
        int numS;

        System.out.println("Привет! Ты готов начать играть в игру? Напиши: Да или Нет");
        Scanner scanner = new Scanner(System.in);
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("да")) {
            for (int y = 0; y < sizeBoard; y++) {
                for (int x = 0; x < sizeBoard; x++) {
                    board[y][x] = "  ";
                }
            }

            for (int i = 0; i <= countMonster; i++) {
                board[random.nextInt(sizeBoard - 1)][random.nextInt(sizeBoard)] = monster;
            }
            board[castleY - 1][castleX - 1] = castle;

            System.out.println("Начинаем играть");

            do {
                System.out.println("Выбери сложность игры(от 1 до 5):");
                difficultGame = scanner.nextInt();
            } while (difficultGame < 1 || difficultGame > 5);

            System.out.println("Выбранная сложность: " + difficultGame + "\t");

            while (!(castleX == personX && castleY == personY)) {

                board[personY - 1][personX - 1] = person;
                outputBoard(board, sizeBoard);

                if (personLive == 0 && resurrections < 1) {
                    System.out.println("Даю тебе шанс на жизнь" +
                            "\nТы должен решить мой самый сложный пример");
                    numF = random.nextInt(9999);
                    numS = random.nextInt(9999);
                    System.out.println("Сколько будет " + numF + " + " + numS + "?");
                    if (scanner.nextInt() == numF + numS) {
                        System.out.println("Молодец!");
                        personLive++;
                        resurrections++;
                        outputBoard(board, sizeBoard);
                    } else {
                        System.out.println("Ты проиграл.");
                        System.exit(1);
                    }
                } else if (personLive < 0) {
                    System.out.println("смерть");
                    break;
                }

                System.out.println("Введите куда будет ходить персонаж(ход возможен только по вертикали и горизонтали на одну клетку;" +
                        "\nКоординаты персонажа - (x: " + personX + ", y: " + personY + ")), " + "пример для хода '1 5'" +
                        "\nКоличество жизней - " + personLive);

                int x = scanner.nextInt();
                int y = scanner.nextInt();

                if (((x == personX && Math.abs(y - personY) == 1) || (y == personY && Math.abs(x - personX) == 1)) && ((x < 6 && x > 0) && (y < 6 && y > 0))) {

                    if (board[y - 1][x - 1].equals("  ")) {
                        board[personY - 1][personX - 1] = "  ";
                        personX = x;
                        personY = y;
                        board[personY - 1][personX - 1] = person;
                        step++;
                        System.out.println("Ход корректный; Новые координаты: " + personX + ", " + personY + "\nХод номер: " + step);
                    } else if (board[y - 1][x - 1].equals(castle)) {
                        step++;
                        System.out.println("Вы прошли игру!" + "\nЗа " + step + " шагов ты прошел игру!");
                        break;
                    } else {

                        if (taskMonster(difficultGame, scanner)) {
                            board[personY - 1][personX - 1] = "  ";
                            personX = x;
                            personY = y;

                            step++;
                            System.out.println("Ход корректный; Новые координаты: " + personX + ", " + personY + "\nХод номер: " + step);
                        } else {
                            personLive--;
                            System.out.println("Вы потеряли жизнь! Осталось: " + personLive);
                        }
                    }
                } else {
                    System.out.println("Некорректный ход.\nПопробуйте еще раз.");
                }
                if (personLive < 1 && resurrections > 0) {
                    System.out.println("Ты проиграл!");
                    break;
                }
            }
        } else {
            System.out.println("Почему ты не захотел со мной играть");
            System.out.println("Приходи ещё!");
        }
        scanner.close();
    }


    static boolean taskMonster(int difficultGame, Scanner scanner) {
        Random random = new Random();
        int numF, numS, numT;

        switch (difficultGame) {
            case 1:
                numF = random.nextInt(100);
                numS = random.nextInt(100);
                System.out.println("Уровень 1: Тебе нужно решить задачку!!!\nСколько будет " + numF + " + " + numS + "?");
                if (numF + numS == scanner.nextInt()) {
                    System.out.println("Молодец!");
                    return true;
                }
                System.out.println("Неправильно" + "\nПравильно: " + (numF + numS));
                break;

            case 2:
                numF = random.nextInt(10);
                numS = random.nextInt(10);
                System.out.println("Уровень 2: Монстр требует знать таблицу умножения!\nСколько будет " + numF + " * " + numS + "?");
                if (numF * numS == scanner.nextInt()) {
                    System.out.println("Молодец!");
                    return true;
                }
                System.out.println("Неправильно" + "\nПравильно: " + (numF * numS));
                break;

            case 3:
                numF = random.nextInt(100);
                numS = random.nextInt(100);
                numT = random.nextInt(50);
                System.out.println("Уровень 3: Тройной удар!\nСколько будет " + numF + " + " + numS + " - " + numT + "?");
                if (numF + numS - numT == scanner.nextInt()) {
                    System.out.println("Молодец!");
                    return true;
                }
                System.out.println("Неправильно" + "\nПравильно: " + (numF + numS - numT));
                break;

            case 4:
                numF = random.nextInt(20);
                numS = random.nextInt(20);
                numT = random.nextInt(20);
                System.out.println("Уровень 4: Порядок действий!\nСколько будет " + numF + " * " + numS + " + " + numT + "?");
                if (numF * numS + numT == scanner.nextInt()) {
                    System.out.println("Молодец!");
                    return true;
                }
                System.out.println("Неправильно" + "\nПравильно: " + (numF * numS + numT));
                break;

            case 5:
                numF = random.nextInt(100);
                numS = random.nextInt(100);
                numT = random.nextInt(3);
                System.out.println("Уровень 5: Работа со скобоками!\nСколько будет (" + numF + " + " + numS + ") * " + numT + "?");
                if ((numF + numS) * numT == scanner.nextInt()) {
                    System.out.println("Молодец!");
                    return true;
                }
                System.out.println("Неправильно, неучь!" + "\nПравильно: " + ((numF + numS) * numT));
                break;
        }
        return false;
    }

    static void outputBoard(String[][] board, int sizeBoard) {
        String leftBlock = " | ";
        String rightBlock = " |";
        String wall = " + —— + —— + —— + —— + —— + ";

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