package org.example.springboothello.vo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HealthVO {
    private String appName;
    private String version;
    private String serverTime;
    private String status;

    // 构造方法（自动填充时间和状态）
    public HealthVO(String appName, String version) {
        this.appName = appName;
        this.version = version;
        // 格式化当前时间
        this.serverTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.status = "UP";  // 固定为 UP（简化版）
    }

    // Getter & Setter
    public String getAppName() { return appName; }
    public void setAppName(String appName) { this.appName = appName; }
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    public String getServerTime() { return serverTime; }
    public void setServerTime(String serverTime) { this.serverTime = serverTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}