class TV implements Device {
    public void turnOn() {
        System.out.println("Turning on the TV");
    }

    public void turnOff() {
        System.out.println("Turning off the TV");
    }

    public void setVolume(int volume) {
        System.out.println("Setting TV volume to " + volume);
    }
}