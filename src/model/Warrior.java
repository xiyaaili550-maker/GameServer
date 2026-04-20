package model;

public class Warrior {
    class Warrioe extends Player {
        private int defense;
        public Warrioe(String name) {
            super(name);
            this.defense = 50;
        }
        public void block(){
            System.out.println(name + "攻击敌人，造成中等伤害");
        }

        @Override
        public int getExoThreshold() {
            return level * 10;
        }
    }
}
