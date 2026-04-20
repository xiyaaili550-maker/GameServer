package model;

public class Mage {
    class mage extends Player {
        private int mana;
        public mage(String name) {
            super(name);
            this.mana = 100;
        }
        public void castspell(){
            System.out.println(name + " 释放技能！");
        }

        @Override
        public int getExoThreshold() {
            return level * 12;
        }
    }
}
