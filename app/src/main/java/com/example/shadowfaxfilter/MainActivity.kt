package com.example.shadowfaxfilter
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(40,50,40,30) }
  layout.addView(TextView(this).apply { text = "SHADOWFAX ORDER FILTER"; textSize = 23f })
  layout.addView(TextView(this).apply { text = "Minimum earning: ₹100\nMaximum combined distance: 10 km\nFloating overlay + voice alerts"; textSize = 17f })
  layout.addView(Button(this).apply { text = "1. Enable accessibility reader"; setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) } })
  layout.addView(Button(this).apply { text = "2. Allow floating overlay"; setOnClickListener { if (!Settings.canDrawOverlays(this@MainActivity)) startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName"))) } })
  layout.addView(Button(this).apply { text = "3. Enable filter"; setOnClickListener { OrderAccessibilityService.enabled = true } })
  layout.addView(Button(this).apply { text = "Stop filter"; setOnClickListener { OrderAccessibilityService.enabled = false } })
  layout.addView(TextView(this).apply { text = "This app only reads visible order text. It never taps accept/reject or modifies Shadowfax allocation." })
  setContentView(layout)
 }
}
