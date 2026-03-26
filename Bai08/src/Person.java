public class Person{
    private String name;
    private Person me;

    public Person(String name){
        this.name = name;
        this.me = null;
    }
    public void setMe(Person other){
        this.me = other;

    }
    public Person getMe(){
        return me;
    }
    public String getName(){
        return name;
    }
}