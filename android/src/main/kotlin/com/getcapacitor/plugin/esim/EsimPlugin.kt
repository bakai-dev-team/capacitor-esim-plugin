package com.getcapacitor.plugin.esim

import android.os.Build
import androidx.annotation.RequiresApi
import com.getcapacitor.JSObject
import com.getcapacitor.Plugin
import com.getcapacitor.PluginCall
import com.getcapacitor.PluginMethod
import com.getcapacitor.annotation.CapacitorPlugin

@CapacitorPlugin(name = "Esim")
class EsimPlugin : Plugin() {
    private var implementation: Esim? = null

    override fun load() {
        implementation = Esim(bridge)
    }

    @RequiresApi(Build.VERSION_CODES.P)
    @PluginMethod
    fun isAvailable(call: PluginCall) {
        val ret = JSObject()
        ret.put("value", implementation!!.isAvailable())
        call.resolve(ret)
    }
}
