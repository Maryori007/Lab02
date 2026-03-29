package smarthome

class SmartHome(
    val smartTv: SmartTvDevice,
    val smartLight: SmartLightDevice
) {

    fun turnOnTv() {
        smartTv.turnOn()
    }

    fun turnOffTv() {
        smartTv.turnOff()
    }

    fun turnOnLight() {
        smartLight.turnOn()
    }

    fun turnOffLight() {
        smartLight.turnOff()
    }

    fun decreaseTvVolume() {
        smartTv.decreaseVolume()
    }

    fun changeTvChannelToPrevious() {
        smartTv.previousChannel()
    }

    fun printSmartTvInfo() {
        smartTv.printDeviceInfo()
    }

    fun printSmartLightInfo() {
        smartLight.printDeviceInfo()
    }

    fun decreaseLightBrightness() {
        smartLight.decreaseBrightness()
    }
}