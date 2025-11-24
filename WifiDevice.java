public class WifiDevice {

    private String address;
    private String essid;
    private String mode;
    private Byte channel;
    private Byte signal;
    private String quality;
    private String encryption;


    public WifiDevice(String address, String essid, String mode, Byte channel, 
                      Byte signal, String quality, String encryption) {
        this.address = address;
        this.essid = essid;
        this.mode = mode;
        this.channel = channel;
        this.signal = signal;
        this.quality = quality;
        this.encryption = encryption;
    }

    public String getAddress() {
        return address;
    }


    public String getESSID() {
        return essid;
    }


    public String getMode() {
        return mode;
    }

    public Byte getChannel() {
        return channel;
    }

    public Byte getSignal() {
        return signal;
    }

    public String getQuality() {
        return quality;
    }

    public String getEncryption() {
        return encryption;
    }

    public String toString() {
        return "设备详细信息: {" +
               " MAC='" + address + '\'' +
               ", SSID='" + essid + '\'' +
               ", Mode='" + mode + '\'' +
               ", Channel=" + channel +
               ", Signal=" + signal + " dBm" +
               ", Quality='" + quality + '\'' +
               ", Encryption='" + encryption + '\'' +
               " }";
    }
}