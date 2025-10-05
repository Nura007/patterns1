class AdvancedRemote extends RemoteControl {
    public AdvancedRemote(Device device) {
        super(device);
    }

    public void play() {
        System.out.println("Playing the device");
    }
}
