package com.example.newskmp

import platform.UIKit.UIDevice

class IOSPlatform : Platform {
    override val name: String = UIDevice.currentDevice.run { "$systemName $systemVersion" }
}

actual fun getPlatform(): Platform = IOSPlatform()
