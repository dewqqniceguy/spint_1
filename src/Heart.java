public class Heart extends Monster {
    private final String symbol = "Ср";

    public Heart(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getMonster() {
        return symbol;
    }

    @Override
    public boolean taskMonster(int difficultGame) {

        return true;
    }

    public String getCollectMessage() {
        return "Вы подобрали сердце! +1 жизнь. ";
    }
}