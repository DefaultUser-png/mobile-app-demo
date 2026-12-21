package com.example.doordashtwo.common

import java.net.URL
import kotlin.jvm.javaClass

fun runOrLoad(runQuery: () -> String, fallbackJson: String): String? {
    if (DbDriver.enabled) {
        if (!DbDriver.isValid()) return null
        return runQuery()
    }
    if(fallbackJson.isEmpty()) return null
    val url: URL = fallbackJson.javaClass.getResource("/${fallbackJson}.json") ?: return null
    return url.readText()
}