import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

fun main() {
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0)

    server.createContext("/hello") { exchange ->
        val body = "Hello, Kotlin Backend!".toByteArray()
        exchange.sendResponseHeaders(200, body.size.toLong())
        exchange.responseBody.use { it.write(body) }
    }

    server.start()
    println("Server berjalan di http://localhost:8080")

    Thread.sleep(10_000)
    server.stop(0)
    println("Server dihentikan")
}