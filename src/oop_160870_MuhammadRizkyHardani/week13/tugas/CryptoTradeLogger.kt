package oop_160870_MuhammadRizkyHardani.week13.tugas

import java.io.File
import java.io.FileNotFoundException

data class TradeRecord(
    val id: Int,
    val symbol: String,
    val type: String,
    val margin: Double,
    val pnl: Double
)

fun TradeRecord.toCsv(): String {
    return "$id,$symbol,$type,$margin,$pnl"
}

fun fromCsvTrade(line: String): TradeRecord? {
    return try {
        val data = line.split(",")

        TradeRecord(
            id = data[0].toInt(),
            symbol = data[1],
            type = data[2],
            margin = data[3].toDouble(),
            pnl = data[4].toDouble()
        )

    } catch (e: Exception) {
        println("(Log) Data korup diabaikan: $line")
        null
    }
}

fun saveTrades(trades: List<TradeRecord>, path: String) {
    File(path).printWriter().use { writer ->
        trades.forEach {
            writer.println(it.toCsv())
        }
    }

    println("Data transaksi berhasil disimpan ke $path")
}

fun loadTrades(path: String): List<TradeRecord> {
    return try {
        File(path).readLines().mapNotNull {
            fromCsvTrade(it)
        }

    } catch (e: FileNotFoundException) {
        println("(Error) File tidak ditemukan: $path")
        emptyList()
    }
}


fun main() {

    val trades = listOf(
        TradeRecord(
            id = 1,
            symbol = "BTCUSDT",
            type = "Long",
            margin = 1000.0,
            pnl = 125.50
        ),
        TradeRecord(
            id = 2,
            symbol = "ETHUSDT",
            type = "Short",
            margin = 500.0,
            pnl = -32.75
        ),
        TradeRecord(
            id = 3,
            symbol = "SOLUSDT",
            type = "Long",
            margin = 300.0,
            pnl = 45.25
        )
    )
    saveTrades(trades, "crypto_trades.csv")
    File("crypto_trades.csv").appendText(
        "CORRUPT_ID,DOGEUSDT,Hold,XX,YY\n"
    )
    println("Data korup berhasil ditambahkan untuk pengujian.")

    val loadedData = loadTrades("crypto_trades.csv")

    val totalPnl = loadedData.sumOf {
        it.pnl
    }

    println("\n=== CRYPTO TRADE HISTORY ===")

    loadedData.forEach {
        println(it)
    }

    println("\n=== TOTAL PnL BERSIH: $totalPnl ===")
}