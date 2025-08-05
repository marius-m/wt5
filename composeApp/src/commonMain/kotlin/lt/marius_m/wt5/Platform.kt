package lt.marius_m.wt5

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform