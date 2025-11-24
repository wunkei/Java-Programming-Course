import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DeviceList {
    private List<WifiDevice> devices;

    public DeviceList() {
        this.devices = new ArrayList<>();
    }

    public void readFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("错误: 找不到文件 " + filename);
            return;
        }

        Pattern addressPattern = Pattern.compile("Address:\\s*([0-9A-Fa-f:]{17})");
        Pattern essidPattern = Pattern.compile("ESSID:\\s*(?:\"([^\"]+)\"|(\\S+))");
        Pattern modePattern = Pattern.compile("Mode:([A-Za-z]+)");
        Pattern channelPattern = Pattern.compile("Channel:\\s*(\\d+)");
        Pattern signalPattern = Pattern.compile("(?:Signal level=|Signal:)\\s*(-?\\d+)");
        Pattern qualityPattern = Pattern.compile("(?:Quality=|Quality:)\\s*(\\d+/\\d+)");
        Pattern encryptionPattern = Pattern.compile("(?:Encryption key:|Encryption:)\\s*(.+)");

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            String addr = null, essid = null, mode = "Unknown";
            Byte channel = 0;
            Byte signal = -127;
            String quality = "Unknown", encrypt = "Open";

            while ((line = br.readLine()) != null) {
                line = line.trim();

                Matcher addrMatcher = addressPattern.matcher(line);
                if (addrMatcher.find()) {
                    if (addr != null) {
                        saveDevice(addr, essid, mode, channel, signal, quality, encrypt);
                        essid = null;
                        mode = "Unknown";
                        channel = 0;
                        signal = -127;
                        quality = "Unknown";
                        encrypt = "Open";
                    }
                    addr = addrMatcher.group(1);
                }

                Matcher essidMatcher = essidPattern.matcher(line);
                if (essidMatcher.find())
                    essid = (essidMatcher.group(1) != null) ? essidMatcher.group(1) : essidMatcher.group(2);

                Matcher modeMatcher = modePattern.matcher(line);
                if (modeMatcher.find())
                    mode = modeMatcher.group(1);

                Matcher channelMatcher = channelPattern.matcher(line);
                if (channelMatcher.find()) {
                    try {
                        channel = Byte.parseByte(channelMatcher.group(1));
                    } catch (Exception e) {
                        channel = 0;
                    }
                }

                Matcher signalMatcher = signalPattern.matcher(line);
                if (signalMatcher.find()) {
                    try {
                        signal = Byte.parseByte(signalMatcher.group(1));
                    } catch (Exception e) {
                        signal = -127;
                    }
                }

                Matcher qualMatcher = qualityPattern.matcher(line);
                if (qualMatcher.find())
                    quality = qualMatcher.group(1);

                Matcher encMatcher = encryptionPattern.matcher(line);
                if (encMatcher.find())
                    encrypt = encMatcher.group(1);
            }

            if (addr != null) {
                saveDevice(addr, essid, mode, channel, signal, quality, encrypt);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void saveDevice(String addr, String essid, String mode, Byte channel, Byte signal, String qual,
            String enc) {
        if (essid == null || essid.equals("unknown"))
            essid = "<Hidden SSID>";
        devices.add(new WifiDevice(addr, essid, mode, channel, signal, qual, enc));
    }

    public void findByAddress(String targetAddress) {
        System.out.println(">>> 查找 Address: " + targetAddress);
        boolean found = false;
        for (WifiDevice device : devices) {
            if (device.getAddress().equalsIgnoreCase(targetAddress)) {
                System.out.println(device);
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println("未找到该设备。");
    }

    public void findByEssid(String targetEssid) {
        System.out.println(">>> 查找 ESSID: " + targetEssid);
        boolean found = false;
        for (WifiDevice device : devices) {
            if (device.getESSID().equals(targetEssid)) {
                System.out.println(device);
                found = true;
            }
        }
        if (!found)
            System.out.println("未找到该设备。");
    }

    public void findStrongerThan(int threshold) {
        System.out.println(">>> 查找信号强于 " + threshold + " dBm 的设备:");
        boolean found = false;
        for (WifiDevice device : devices) {
            if (device.getSignal() > threshold) {
                System.out.println(device);
                found = true;
            }
        }
        if (!found)
            System.out.println("未找到符合条件的设备。");
    }

    public void findByChannel(int targetChannel) {
        System.out.println(">>> 查找 Channel: " + targetChannel);
        boolean found = false;
        for (WifiDevice device : devices) {
            if (device.getChannel() == targetChannel) {
                System.out.println(device);
                found = true;
            }
        }
        if (!found)
            System.out.println("未找到该信道的设备。");
    }

    public void printAllAddresses() {
        System.out.println("\n[所有 Address 列表]");
        for (WifiDevice d : devices)
            System.out.println(d.getAddress());
    }

    public void printAllESSIDs() {
        System.out.println("\n[所有 ESSID 列表]");
        for (WifiDevice d : devices)
            System.out.println(d.getESSID());
    }

    public void printAllChannels() {
        System.out.println("\n[所有 Channel 列表]");
        for (WifiDevice d : devices)
            System.out.println("MAC: " + d.getAddress() + " -> Ch: " + d.getChannel());
    }
}