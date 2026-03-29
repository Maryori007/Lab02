package smarthome

class SmartTvDevice(name: String, category: String) : SmartDevice(name, category) {

    override val deviceType = "Smart TV"

    var volume = 10
    var channel = 1

    fun increaseVolume() {
        if (deviceStatus == "on") {
            volume++
            println("Volumen aumentado a $volume")
        }
    }

    fun decreaseVolume() {
        if (deviceStatus == "on") {
            volume--
            println("Volumen disminuido a $volume")
        }
    }

    fun nextChannel() {
        if (deviceStatus == "on") {
            channel++
            println("Canal actual: $channel")
        }
    }

    fun previousChannel() {
        if (deviceStatus == "on") {
            channel--
            println("Canal actual: $channel")
        }
    }
}