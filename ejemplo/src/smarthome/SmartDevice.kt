package smarthome

open class SmartDevice(val name: String, val category: String) {

    var deviceStatus = "off"
    var deviceTurnOnCount = 0

    open val deviceType = "unknown"

    open fun turnOn() {
        deviceStatus = "on"
        deviceTurnOnCount++
    }

    open fun turnOff() {
        deviceStatus = "off"
    }

    fun printDeviceInfo() {
        println("Device name: $name, category: $category, type: $deviceType")
    }
}