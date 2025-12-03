package kingdee.fm.designMode.memento.demo;

public class Originator {

    private String state = "原始对象";

    private String id;

    private String name;

    private String phone;

    public Memento Create( ){
        return new Memento(id, name, phone);
    }

    public void restore(Memento memento){
        this.id = memento.getId();
        this.name = memento.getName();
        this.phone = memento.getPhone();
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String toString(){
        return "Originator{" +
                ", state='" + state + " \'" +
                ", id='" + id + " \'" +
                ", name='" + name + " \'" +
                ", phone='" + phone + " \'" +
                "}";
    }
}
