package com.example.shadowfaxfilter
import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.graphics.PixelFormat
import android.os.Build
import android.provider.Settings
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView
import java.util.Locale
class OrderAccessibilityService : AccessibilityService(), TextToSpeech.OnInitListener {
 private var tts: TextToSpeech? = null
 private var wm: WindowManager? = null
 private var badge: TextView? = null
 private var last = ""
 private var lastTime = 0L
 override fun onServiceConnected() { super.onServiceConnected(); tts = TextToSpeech(this, this); wm = getSystemService(WINDOW_SERVICE) as WindowManager }
 override fun onInit(status: Int) { if (status == TextToSpeech.SUCCESS) tts?.language = Locale.getDefault() }
 override fun onAccessibilityEvent(event: AccessibilityEvent?) {
  if (!enabled || event == null || event.packageName?.toString() == packageName) return
  val root = rootInActiveWindow ?: return
  val text = StringBuilder(); collect(root, text, 0)
  val order = OrderParser.parse(text.toString())
  val match = order.matches()
  if (match == null) { show("UNVERIFIED ORDER\nNeed clearly labelled earning + pickup + delivery distance", 0xFF9A6700.toInt()); return }
  val km = order.totalKm() ?: return; val pay = order.earning ?: return
  if (match) {
   show("MATCHING ORDER\n₹${"%.0f".format(pay)} • ${"%.1f".format(km)} km", 0xFF16834A.toInt())
   speak("Matching order. ${pay.toInt()} rupees. ${"%.1f".format(km)} kilometres.")
  } else show("NOT MATCHING\n₹${"%.0f".format(pay)} • ${"%.1f".format(km)} km", 0xFFB3261E.toInt())
 }
 private fun collect(n: AccessibilityNodeInfo, out: StringBuilder, depth: Int) {
  if (depth > 16) return
  n.text?.let { if (it.isNotBlank()) out.append(it).append(' ') }
  n.contentDescription?.let { if (it.isNotBlank()) out.append(it).append(' ') }
  for (i in 0 until n.childCount) n.getChild(i)?.let { child -> collect(child,out,depth+1); child.recycle() }
 }
 private fun show(msg: String, color: Int) {
  if (!Settings.canDrawOverlays(this)) return
  if (badge == null) {
   badge = TextView(this).apply { setTextColor(-1); textSize = 16f; setPadding(24,18,24,18) }
   val type = if (Build.VERSION.SDK_INT >= 26) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY else WindowManager.LayoutParams.TYPE_PHONE
   val lp = WindowManager.LayoutParams(-2,-2,type,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,PixelFormat.TRANSLUCENT).apply { gravity = Gravity.TOP or Gravity.END; x=12; y=130 }
   wm?.addView(badge,lp)
  }
  badge?.text = msg; badge?.setBackgroundColor(color)
 }
 private fun speak(msg: String) {
  val now = System.currentTimeMillis()
  if (msg == last && now-lastTime < 20000) return
  last=msg; lastTime=now; tts?.speak(msg,TextToSpeech.QUEUE_FLUSH,null,"matching-order")
 }
 override fun onInterrupt() {}
 override fun onDestroy() { badge?.let { try { wm?.removeView(it) } catch (_: Exception) {} }; tts?.shutdown(); super.onDestroy() }
 companion object { @Volatile var enabled = false }
}
