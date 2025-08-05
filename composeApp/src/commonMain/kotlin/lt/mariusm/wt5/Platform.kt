package lt.mariusm.wt5

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform