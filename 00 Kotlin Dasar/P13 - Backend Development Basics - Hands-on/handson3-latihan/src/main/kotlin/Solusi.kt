import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

fun main() {
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0)

    server.createContext("/echo") { exchange ->
        if (exchange.requestMethod != "POST") {
            exchange.sendResponseHeaders(405, -1)
            exchange.close()
            return@createContext
        }

        val requestBytes: ByteArray = exchange.requestBody.readBytes()

        val panjang = if (requestBytes.isEmpty()) -1L else requestBytes.size.toLong()
        exchange.sendResponseHeaders(200, panjang)
        exchange.responseBody.use { it.write(requestBytes) }
    }

    server.createContext("/") { exchange ->
        val body = "Not Found: ${exchange.requestURI.path}".toByteArray()
        exchange.sendResponseHeaders(404, body.size.toLong())
        exchange.responseBody.use { it.write(body) }
    }

    server.start()
    println("Server berjalan di http://localhost:8080")
    println("Coba: curl -X POST -d 'halo dunia' http://localhost:8080/echo")
    println("Coba: curl -i http://localhost:8080/tidak-ada")

    Thread.sleep(10_000)
    server.stop(0)
    println("Server dihentikan")
}