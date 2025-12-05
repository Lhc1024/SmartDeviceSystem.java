// 1. 定义一个基类：所有设备的通用模板
class SmartDevice {
    // 1.1 使用private封装核心属性（体现封装性）
    private String deviceId;    // 设备ID
    private boolean isOnline;   // 在线状态

    // 1.2 构造方法：创建对象时初始化属性
    public SmartDevice(String deviceId) {
        this.deviceId = deviceId;
        this.isOnline = true; // 默认在线
    }

    // 1.3 公共方法：提供访问和操作的"窗口"（体现封装）
    public String getDeviceId() {
        return deviceId;
    }

    public void setOnline(boolean online) {
        isOnline = online;
        String status = online ? "上线" : "离线";
        System.out.println("设备 " + deviceId + " 已" + status);
    }

    // 1.4 定义一个通用行为，子类可以重写它（为多态做准备）
    public void reportStatus() {
        String status = isOnline ? "运行中" : "离线";
        System.out.println("设备[" + deviceId + "] 状态: " + status);
    }

    public void start() {
        System.out.println("设备[" + deviceId + "] 启动...");
    }
}

// 2. 创建子类：体温计（继承自SmartDevice）
class Thermometer extends SmartDevice {
    private double currentTemperature; // 体温计特有属性

    // 2.1 子类构造方法，用super调用父类构造方法
    public Thermometer(String deviceId) {
        super(deviceId); // 调用父类构造方法
        this.currentTemperature = 36.5; // 默认体温
    }

    // 2.2 体温计特有方法
    public void measureTemperature() {
        // 模拟测量：在36.0-37.5之间生成随机温度
        currentTemperature = 36.0 + Math.random() * 1.5;
        System.out.println("体温计[" + getDeviceId() + "] 测量结果: "
                + String.format("%.1f", currentTemperature) + "°C");
    }

    // 2.3 重写父类方法（体现多态）
    @Override
    public void reportStatus() {
        super.reportStatus(); // 先调用父类方法
        System.out.println("  当前温度: " + String.format("%.1f", currentTemperature) + "°C");
    }
}

// 3. 创建另一个子类：智能门闸
class SmartGate extends SmartDevice {
    private boolean isOpen; // 门闸特有属性：是否打开

    public SmartGate(String deviceId) {
        super(deviceId);
        this.isOpen = false; // 默认关闭
    }

    // 门闸特有方法
    public void openGate() {
        if (!isOpen) {
            isOpen = true;
            System.out.println("门闸[" + getDeviceId() + "] 已开启");
        }
    }

    public void closeGate() {
        if (isOpen) {
            isOpen = false;
            System.out.println("门闸[" + getDeviceId() + "] 已关闭");
        }
    }

    // 重写父类方法
    @Override
    public void reportStatus() {
        super.reportStatus();
        String gateStatus = isOpen ? "开启" : "关闭";
        System.out.println("  门闸状态: " + gateStatus);
    }
}

// 4. 主类：程序入口
public class SmartDeviceSystem {
    public static void main(String[] args) {
        System.out.println("=== 智能设备管理系统启动 ===");

        // 4.1 创建不同类型的设备对象
        Thermometer thermo1 = new Thermometer("TEM-001");
        Thermometer thermo2 = new Thermometer("TEM-002");
        SmartGate gate1 = new SmartGate("GATE-001");

        // 4.2 将所有设备放入数组中（体现多态：子类对象可赋给父类引用）
        SmartDevice[] allDevices = {thermo1, thermo2, gate1};

        // 4.3 统一启动所有设备
        System.out.println("\n--- 启动所有设备 ---");
        for (SmartDevice device : allDevices) {
            device.start();
        }

        // 4.4 调用各设备的特有方法
        System.out.println("\n--- 设备专项操作 ---");
        thermo1.measureTemperature();
        thermo2.measureTemperature();
        gate1.openGate();

        // 4.5 统一报告状态（多态的威力：同一方法，不同表现）
        System.out.println("\n--- 设备状态报告 ---");
        for (SmartDevice device : allDevices) {
            device.reportStatus(); // 这里会根据实际对象类型调用对应的方法
        }

        // 4.6 模拟设备离线
        System.out.println("\n--- 系统维护 ---");
        gate1.setOnline(false);
        gate1.reportStatus();

        System.out.println("\n=== 系统运行结束 ===");
    }
}