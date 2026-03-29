package smarthome

class SmartLightDevice(name: String, category: String) : SmartDevice(name, category) {

    override val deviceType = "Smart Light"

    var brightness = 50

    fun increaseBrightness() {
        if (deviceStatus == "on") {
            brightness++
            println("Brillo aumentado a $brightness")
        }
    }

    fun decreaseBrightness() {
        if (deviceStatus == "on") {
            brightness--
            println("Brillo disminuido a $brightness")
        }
    }
}