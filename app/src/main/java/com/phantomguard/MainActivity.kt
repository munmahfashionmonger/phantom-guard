package com.phantomguard

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
  override fun onCreate(state: Bundle?) {
    super.onCreate(state)
    setContentView(TextView(this).apply { text = "PHANTOM GUARD"; textSize = 24f; setPadding(48, 96, 48, 48) })
  }
}
