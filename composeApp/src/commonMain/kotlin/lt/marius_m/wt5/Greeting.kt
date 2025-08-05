package lt.marius_m.wt5

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello world, ${platform.name}! MariusM"
    }
}