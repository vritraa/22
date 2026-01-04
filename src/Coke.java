public class Coke {
    private int volume; // ml
    private boolean cold;

    public Coke(int volume, boolean cold) {
        this.volume = volume;
        this.cold = cold;
    }

    public void drink() {
        if (volume <= 0) {
            System.out.println("The bottle is empty.");
            return;
        }

        System.out.println("You drink the Coke. Refreshing.");
        volume -= 250;
    }

    public void info() {
        System.out.println("Volume left: " + volume + " ml");
        System.out.println("Cold: " + cold);
    }
}
