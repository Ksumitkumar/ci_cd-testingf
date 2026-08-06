package com.example.untitled1

import android.content.Intent
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.BinaryMessenger
import io.flutter.plugin.common.MethodChannel
import kotlinx.coroutines.channels.Channel
import kotlin.jvm.java

class MainActivity : FlutterActivity() {

    private val CHANNEL = "flutter_test"
    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        MethodChannel(
            flutterEngine.dartExecutor.binaryMessenger,
            CHANNEL
        ).setMethodCallHandler { call, result ->

        when(call.method){

            ("login")->{
                val intent= Intent(this@MainActivity,LoginScreenActvity::class.java)
                startActivity(intent)
                result.success("login button successfully")
            }
        }

        }

    }
}
