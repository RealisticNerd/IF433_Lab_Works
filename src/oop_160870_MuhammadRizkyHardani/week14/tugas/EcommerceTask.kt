package oop_160870_MuhammadRizkyHardani.week14.tugas

import java.io.File
import java.io.FileOutputStream

class BadOrderProcessor {
    private val file = File("orders.csv")

    fun processOrder(itemName: String, basePrice: Double, customerType: String) {
        val finalPrice = when (customerType) {
            "REGULAR" -> basePrice
            "VIP" -> basePrice * 0.90
            else -> basePrice
        }
        println("Memproses pesanan $itemName seharga $finalPrice")
        file.appendText("$itemName, $finalPrice, $customerType\n")
        println("Email terkirim: Pesanan $itemName Anda telah dikonfirmasi!")
    }
}

interface OrderRepository {
    fun saveOrder(record: String)
}

class CsvOrderRepository(private val file: File = File("orders.csv")) : OrderRepository {
    override fun saveOrder(record: String) {
        FileOutputStream(file, true).bufferedWriter().use { writer ->
            writer.write("$record\n")
        }
    }
}

interface NotificationService {
    fun sendNotification(message: String)
}

class EmailNotifier : NotificationService {
    override fun sendNotification(message: String) {
        println("Email terkirim: $message")
    }
}

interface PricingStrategy {
    fun calculate(price: Double): Double
}

class RegularPricing : PricingStrategy {
    override fun calculate(price: Double) = price
}

class VipPricing : PricingStrategy {
    override fun calculate(price: Double) = price * 0.90
}

class SafeOrderProcessor(
    private val repo: OrderRepository,
    private val notifier: NotificationService
) {
    fun processOrder(itemName: String, basePrice: Double, strategy: PricingStrategy) {
        val finalPrice = strategy.calculate(basePrice)
        println("Memproses pesanan $itemName seharga $finalPrice")
        repo.saveOrder("$itemName, $finalPrice, ${strategy::class.simpleName}")
        notifier.sendNotification("Pesanan $itemName Anda telah dikonfirmasi!")
    }
}

fun main() {
    val processor = SafeOrderProcessor(
        repo = CsvOrderRepository(File("orders_refactored.csv")),
        notifier = EmailNotifier()
    )
    processor.processOrder("Mechanical Keyboard", 1_200_000.0, RegularPricing())
    processor.processOrder("Ultrawide Monitor", 4_500_000.0, VipPricing())
}