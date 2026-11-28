package com.example.shadowfaxfilter
data class OrderCandidate(val earning: Double?, val pickupKm: Double?, val deliveryKm: Double?, val combinedKm: Double? = null) {
 fun totalKm(): Double? = combinedKm ?: if (pickupKm != null && deliveryKm != null) pickupKm + deliveryKm else null
 fun matches(minEarning: Double = 100.0, maxKm: Double = 10.0): Boolean? {
  val e = earning ?: return null; val d = totalKm() ?: return null
  return e >= minEarning && d <= maxKm
 }
 fun rupeesPerKm(): Double? { val e = earning ?: return null; val d = totalKm()?.takeIf { it > 0 } ?: return null; return e / d }
}
object OrderParser {
 private val money = Regex("""(?i)(?:₹|rs\.?\s*)(\d{1,5}(?:\.\d{1,2})?)""")
 private val pickup = Regex("""(?i)(?:pickup|pick\s*up)\s*(?:distance)?\s*[:\-]?\s*(\d+(?:\.\d+)?)\s*km""")
 private val delivery = Regex("""(?i)(?:delivery|drop|destination)\s*(?:distance)?\s*[:\-]?\s*(\d+(?:\.\d+)?)\s*km""")
 private val total = Regex("""(?i)(?:total\s*(?:distance|order\s*distance))\s*[:\-]?\s*(\d+(?:\.\d+)?)\s*km""")
 fun parse(text: String): OrderCandidate = OrderCandidate(
  money.find(text)?.groupValues?.get(1)?.toDoubleOrNull(),
  pickup.find(text)?.groupValues?.get(1)?.toDoubleOrNull(),
  delivery.find(text)?.groupValues?.get(1)?.toDoubleOrNull(),
  total.find(text)?.groupValues?.get(1)?.toDoubleOrNull())
}
