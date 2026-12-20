package com.example.selfcontrol.installer

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var statusTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusTextView = findViewById(R.id.statusTextView)

        findViewById<Button>(R.id.btnOpenAppInfo).setOnClickListener {
            openAppInfo()
        }
        findViewById<Button>(R.id.btnAccessibilitySettings).setOnClickListener {
            openAccessibilitySettings()
        }
        findViewById<Button>(R.id.btnDeviceAdminSettings).setOnClickListener {
            openDeviceAdminSettings()
        }
    }

    override fun onResume() {
        super.onResume()
        updateInstallationStatus()
    }

    private fun updateInstallationStatus() {
        statusTextView.text = if (isSelfControlInstalled()) {
            getString(R.string.status_installed)
        } else {
            getString(R.string.status_not_installed)
        }
    }

    private fun isSelfControlInstalled(): Boolean {
        return try {
            packageManager.getPackageInfo("com.example.selfcontrol", 0)
            true
        } catch (e: Exception) {
            false
        }
    }

    private fun openAppInfo() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.parse("package:com.example.selfcontrol")
        }
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            startActivity(Intent(Settings.ACTION_APPLICATION_SETTINGS))
        }
    }

    private fun openAccessibilitySettings() {
        try {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        } catch (e: ActivityNotFoundException) {
            // Device does not expose this screen; ignore.
        }
    }

    private fun openDeviceAdminSettings() {
        try {
            startActivity(Intent(Settings.ACTION_SECURITY_SETTINGS))
        } catch (e: ActivityNotFoundException) {
            startActivity(Intent(Settings.ACTION_SETTINGS))
        }
    }
}
