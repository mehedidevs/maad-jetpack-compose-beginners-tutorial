package com.mehedi.maadjetpackcompose

import android.content.ComponentCallbacks2
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MemoryActivity : AppCompatActivity(), ComponentCallbacks2  {

    private val idList = arrayListOf<Int>()


    override fun onCreate(savedInstanceState: Bundle?) {
        logCurrentMemoryProfile("onCreate start")
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_memory)

        logCurrentMemoryProfile("onCreate after setContentView")

        Thread {
            Thread.sleep(10000)
            logCurrentMemoryProfile("onCreate end after delay")
        }.start()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun execute(view: View) {
        for (i in 1..1000000) {
            idList.add(i)
        }
        logCurrentMemoryProfile("execute current idList size : ${idList.size}")
    }

    // adb shell am send-trim-memory com.outcomeschool.android.memory.usage 1
    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        Log.d("MainActivity", "onTrimMemory")
    }

}