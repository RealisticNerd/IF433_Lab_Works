package oop_160870_MuhammadRizkyHardani.week09.tugas

data class TradeLog(
    val pair: String,
    val position: String,
    val leverage: Int,
    val roe: Double,
    val status: String
)