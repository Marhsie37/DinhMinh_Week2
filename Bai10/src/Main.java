public class Main {
    public static void main(String[] args){
        CentralHub hub = new CentralHub();
        SmartLight light1 = new SmartLight("L01", "Living room light", 80);
        light1.displayInfo();
        SmartLight light2 = new SmartLight("L02", "Sleep light");
        light2.displayInfo();
        light1.setBrightness("ECO");
        light2.setBrightness("ECO");
        light1.connectToHub(hub);
        light2.connectToHub(hub);
        light1.displayInfo();
        light2.displayInfo();
        light1.setBrightness("MAX");
        light2.setBrightness("MIN");
        light1.displayInfo();
        light2.displayInfo();
    }
}
