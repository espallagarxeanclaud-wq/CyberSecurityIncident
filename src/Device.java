public class Device {
    private String deviceId;
    private String deviceType;
    private String ipAddress;

    public Device(String deviceId, String deviceType, String ipAddress) {
        setDeviceId(deviceId);
        setDeviceIdType(deviceType);
        setIpAddress(ipAddress);
    }

    public String getDeviceId() {
        return deviceId;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setDeviceId(String deviceId) {
        if (deviceId == null || deviceId.trim().isEmpty()) {
            throw new IllegalArgumentException("Device ID cannot be null or empty.");
        }

        this.deviceId = deviceId.trim();
    }

    public void setDeviceType(String deviceType) {
        if (deviceType == null || deviceType.trim().isEmpty()) {
            throw new IllegalArgumentException("Device type cannot be null or empty.");
        }

        this.deviceType = deviceType.trim();
    }

    public void setIpAddress(String ipAddress) {
        if (ipAddress == null || ipAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("IP address cannot be null or empty.");
        }

        this.deviceId = deviceId.trim();
    }

    @Override
    public String toString() {
        return "Device{" +
                "deviceId='" + deviceId + '\'' +
                ", deviceType='" + deviceType + '\'' +
                ", ipAddress='" + ipAddress + '\'' +
                '}';
    }
}
