public class SmartLight{
    private String id;
    private String name;
    private int brightness;

    public SmartLight(String id, String name, int brightness){
        this.id = id;
        this.name = name;
        this.brightness = brightness;
    }
    public SmartLight(String id, String name) {
        this(id, name, 50);}

    public void setBrightness(int brightness) {
        this.brightness = brightness;
        System.out.println("Da cap nhat do sang cua  " + name + " thanh: " + brightness);
    }
    public void setBrightness(String preset) {
        System.out.println( name + " - Chuyen sang che do: " + preset);
        if (preset.equals("MAX")){
            this.setBrightness(100);
        }
        else if (preset.equals("MIN")){
            this.setBrightness(10);
        }
        else if (preset.equals("ECO")){
            this.setBrightness(30);

        }
        else{
            System.out.println("Che do khong hop le, giu nguyen do sang: " + brightness);
        }
    }
    public void connectToHub(CentralHub hub){
        hub.registerDevice(this);
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getBrightness(){
        return brightness;
    }
    public void displayInfo(){
        System.out.println( id + " - " + name + " Do sang : " + brightness);
    }
        
}
