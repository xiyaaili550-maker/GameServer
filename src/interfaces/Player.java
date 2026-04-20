package interfaces;

public class Player implements levelUpable {
    protected String name;
    protected int level;
    protected int exp;
    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.exp = 0;
    }
    public void addExp(int exp) {
        this.exp += exp;
        while (this.exp >= getExoThreshold()) {
            levelUp();
        }
    }

    @Override
    public int getExoThreshold() {
        return level * 10;
    }

    @Override
    public void levelUp() {
        this.level++;
        this.exp = 0;
        System.out.println(name + " 升级了！ 当前等级：" + level);
    }
    public void showInfo(){
        System.out.println("姓名：" + name + " 等级：" + level + " 经验：" + exp);
    }
}
