public class TestDeviceList {

    public static void main(String[] args) {

        String filename = "scanlist.txt";

  
        System.out.println("============== [1. 初始化与文件读取] ==============");
        DeviceList deviceList = new DeviceList();
        deviceList.readFile(filename);


        System.out.println("\n============== [2. 测试: findByAddress] ==============");
        System.out.println("测试 A1: 查找存在的地址 (BC:54:FC:DF:E3:0F)");
        deviceList.findByAddress("BC:54:FC:DF:E3:0F");

        System.out.println("\n测试 A2: 查找不存在的地址 (FF:FF:FF:FF:FF:FF)");
        deviceList.findByAddress("FF:FF:FF:FF:FF:FF");

        System.out.println("\n============== [3. 测试: findByEssid] ==============");
        System.out.println("测试 B1: 查找普通 ESSID (chinafltec)");
        deviceList.findByEssid("chinafltec");

        System.out.println("\n测试 B2: 查找无引号/未知 ESSID (unknown/Hidden)");
        deviceList.findByEssid("<Hidden SSID>"); 

        System.out.println("\n============== [4. 测试: findByChannel] ==============");
        System.out.println("测试 C1: 查找信道 6 的设备");
        deviceList.findByChannel(6);
        
        System.out.println("\n测试 C2: 查找信道 11 的设备");
        deviceList.findByChannel(11);

        System.out.println("\n============== [5. 测试: findStrongerThan] ==============");
        System.out.println("测试 D1: 查找信号强度 > -100 dBm 的设备");
        deviceList.findStrongerThan(-100);

        System.out.println("\n============== [6. 测试: 批量打印功能] ==============");
        deviceList.printAllAddresses();
        deviceList.printAllESSIDs();
        deviceList.printAllChannels();

        System.out.println("\n============== [测试结束] ==============");
    }
    
}