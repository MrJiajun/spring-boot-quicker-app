package kingdee.fm.designMode.strategy.catanddog.object;

import kingdee.fm.designMode.strategy.catanddog.implement.Comparable;
import kingdee.fm.designMode.strategy.catanddog.implement.ComparableSorter;

public class Dog implements Comparable<Dog>{

    private int brak;

    public Dog(int brak){
        this.brak = brak;
    }

    @Override
    public int compareTo(Dog dog) {
        if(this.brak < dog.brak)
            return -1;
        else if (this.brak > dog.brak)
            return 1;
        else
            return 0;
    }

    /**
     * 重写toString方法
     * */
    @Override
    public String toString(){
        return "Dog: { braks = " + brak + "}";
    }

    public static void main(String[] args) {
        Dog[] dogs = new Dog[]{new Dog(1), new Dog(2), new Dog(5), new Dog(3)};

        //选择排序
        ComparableSorter.selectedSort(dogs);

        for (int i = 0; i < dogs.length; i++) {
            System.out.println(dogs[i].toString());
        }
    }
}
