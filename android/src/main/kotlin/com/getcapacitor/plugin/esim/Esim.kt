package com.getcapacitor.plugin.esim

import android.content.pm.PackageManager
import android.os.Build
import android.telephony.euicc.EuiccManager
import androidx.annotation.RequiresApi
import com.getcapacitor.Bridge
import com.getcapacitor.Logger

class Esim(private val bridge: Bridge) {

    @RequiresApi(Build.VERSION_CODES.P)
    fun isAvailable(): Boolean? {
        val context = bridge.context

        val pm = context.packageManager
        val hasFeature = pm.hasSystemFeature(PackageManager.FEATURE_TELEPHONY_EUICC)
        Logger.info("ESIM hasFeature", hasFeature.toString())

        val euiccManager = context.getSystemService(EuiccManager::class.java)
        val enabled = euiccManager?.isEnabled == true
        Logger.info("ESIM enabled", hasFeature.toString())

        val result = hasFeature && enabled

        return result
    }
}
