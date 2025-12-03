package kingdee.fm.designMode.proxy.cglibProxy.realSubject;

public class UserInfo {
    private String FID;

    private String number;

    private String name;

    private int age;

    private int score;

    private String groupId;

    public String getFID() {
        return FID;
    }

    public void setFID(String FID) {
        this.FID = FID;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public UserInfo(String FID, String number, String name, int age){
        this.FID = FID;
        this.number = number;
        this.name = name;
        this.age = age;
    }

}
