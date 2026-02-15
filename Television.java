public class Television {

    private String brand;
    private String model;
    private int volume;   
    private int channel;   
    private String lockPin;
    private boolean isLocked;

    public Television(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.channel = 1;   
        this.isLocked = false;
        this.lockPin = null;
    }



    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getVolume() {
        return volume;
    }

    public int getChannel() {
        return channel;
    }

    public boolean isLocked() {
        return isLocked;
    }



    public void setVolume(int volume) {
        if (volume >= 0 && volume <= 100) {
            this.volume = volume;
        }
    }

    public void volumeUp() {
        if (volume < 100) {
            volume++;
        }
    }

    public void volumeDown() {
        if (volume > 0) {
            volume--;
        }
    }



    public void setChannel(int channel) {
        if (!isLocked && channel >= 1 && channel <= 75) {
            this.channel = channel;
        }
    }

    public void channelUp() {
        if (!isLocked && channel < 75) {
            channel++;
        }
    }

    public void channelDown() {
        if (!isLocked && channel > 1) {
            channel--;
        }
    }



    public void setChildLock(String pin) {
        if (pin != null && pin.matches("\\d{4}")) {
            this.lockPin = pin;
            this.isLocked = true;
        }
    }

    public boolean unlock(String pin) {
        if (lockPin != null && lockPin.equals(pin)) {
            isLocked = false;
            return true;
        }
        return false;
    }
}

