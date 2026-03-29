package smarthome

fun main() {

    val tv = SmartTvDevice("Samsung TV", "Entretenimiento")
    val light = SmartLightDevice("Philips Light", "Iluminación")

    val home = SmartHome(tv, light)

    home.turnOnTv()
    home.turnOnLight()

    home.decreaseTvVolume()
    home.changeTvChannelToPrevious()
    home.decreaseLightBrightness()

    home.printSmartTvInfo()
    home.printSmartLightInfo()

    println("TV encendida ${tv.deviceTurnOnCount} veces")
    println("Luz encendida ${light.deviceTurnOnCount} veces")
}
