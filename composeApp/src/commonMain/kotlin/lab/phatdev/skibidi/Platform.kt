package lab.phatdev.skibidi

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform