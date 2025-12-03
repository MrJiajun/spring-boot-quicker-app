package kingdee.fm.designMode.protorype.deepClone;

import java.io.Serializable;

public class Person implements Serializable {

    private String id;

    private String name;

    private String number;

    private int age;

    public Person() {

    }

    public Person(String name){
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
