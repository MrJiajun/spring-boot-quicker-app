package kingdee.fm.designMode.strategy.catanddog.object;

import kingdee.fm.designMode.strategy.catanddog.implement.ComparableSorter;
import kingdee.fm.designMode.strategy.catanddog.implement.Comparable;

public class Cat implements Comparable<Cat>{

    private int height, weight;

    public Cat(int height, int weight){
        this.height = height;
        this.weight = weight;
    }

    @Override
    public int compareTo(Cat cat) {
        if(this.weight < cat.weight)
            return -1;
        else if (this.weight > cat.weight)
            return 1;
        else
            return 0;
    }

    /**
     * 重写toString方法
     * */
    @Override
    public String toString(){
        return "Cat: { weight = " + weight + ", hieght = " + height + "}";
    }

    public static void main(String[] args) {
        Cat[] cats = new Cat[]{new Cat(1,2), new Cat(2,5), new Cat(5,10), new Cat(3,4)};

        //选择排序
        ComparableSorter.selectedSort(cats);

        for (int i = 0; i < cats.length; i++) {
            System.out.println(cats[i].toString());
        }
    }


}
