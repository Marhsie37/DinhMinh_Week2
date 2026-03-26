public class Main {
    public static void main(String[] args){
        Person p = new Person("Nguyen Quoc Dat");
        p.setMe(p);
        System.out.println("Ten qua me: " + p.getMe().getName());
        p = null;
    }
}
