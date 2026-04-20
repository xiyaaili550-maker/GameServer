package model;

public class Player {
    private String name;
    private int level;
    private int exp;

    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.exp = 0;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getExp() {
        return exp;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }
    public void levelUp() {
        level++;
        exp = 0;
        System.out.println(name + " 升级了！ 当前等级：" + level);
    }
    public void showInfo(){
        System.out.println("姓名：" + name + " 等级：" + level + " 经验：" + exp);
    }
}
