package com.example.demo

import android.content.Context
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin
import com.lagradost.cloudstream3.plugins.Plugin

@CloudstreamPlugin
class DemoPlugin : Plugin() {
    override fun load(context: Context) {
        registerMainAPI(DemoProvider())
    }
}
