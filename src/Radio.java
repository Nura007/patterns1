class Radio implements Device {
    public void turnOn() {
        System.out.println("Turning on the Radio");
    }

    public void turnOff() {
        System.out.println("Turning off the Radio");
    }

    public void setVolume(int volume) {
        System.out.println("Setting Radio volume to " + volume);
    }
}