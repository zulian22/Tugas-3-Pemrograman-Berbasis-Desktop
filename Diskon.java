public class Diskon extends MenuItem {
    private double diskonPersen;

    public Diskon(String nama, double diskonPersen) {
        super(nama, 0.0, "Diskon");
        this.diskonPersen = diskonPersen;
    }

    public double getDiskonPersen() { return diskonPersen; }

    @Override
    public void tampilMenu() {
        System.out.printf("[Diskon]  %-15s | Potongan: %.1f%%\n", getNama(), diskonPersen);
    }

    @Override
    public String toFileFormat() {
        return "Diskon;" + getNama() + ";" + diskonPersen;
    }
}