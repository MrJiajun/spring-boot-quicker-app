package kingdee.fm.designMode.strategy.catanddog;

import kingdee.fm.designMode.strategy.catanddog.implement.ComparableSorter;
import kingdee.fm.designMode.strategy.catanddog.object.Cat;
import kingdee.fm.designMode.strategy.catanddog.object.Dog;

public class StrategyDemo1 {
    public static void main(String[] args) {
        Cat[] cats = new Cat[]{new Cat(1,2), new Cat(2,5), new Cat(5,10), new Cat(3,4)};

        //选择排序
        ComparableSorter.selectedSort(cats);

        for (int i = 0; i < cats.length; i++) {
            System.out.println(cats[i].toString());
        }


        Dog[] dogs = new Dog[]{new Dog(1), new Dog(2), new Dog(5), new Dog(3)};

        //选择排序
        ComparableSorter.selectedSort(dogs);

        for (int i = 0; i < dogs.length; i++) {
            System.out.println(dogs[i].toString());
        }
    }
}
