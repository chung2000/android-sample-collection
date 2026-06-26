package com.example.eventbusapp

import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.os.postDelayed
import com.example.eventbusapp.ui.theme.EventbusappTheme
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

class MainActivity : ComponentActivity() {

    //val context : Context = TODO()
    init{
        instance = this
    }

    companion object {
        lateinit var instance: MainActivity
        fun Context() : Context {
            return instance.applicationContext
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            EventbusappTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Greeting("Eventbus")
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (!EventBus.getDefault().isRegistered(this)) EventBus.getDefault().register(this)

        Handler(Looper.getMainLooper()).postDelayed({
            val id : Int = 3000
            EventBus.getDefault().post(CallEvent(id))
        },3000)

        Handler(Looper.getMainLooper()).postDelayed({
            val id : Int = 6000
            EventBus.getDefault().post(CallEvent(id))
        },6000)


        Handler(Looper.getMainLooper()).postDelayed(delayInMillis = 9000L) {
            // some action
            val id : Int = 9000
            EventBus.getDefault().post(CallEvent(id))
        }
    }

    override fun onPause() {
        super.onPause()
        if (EventBus.getDefault().isRegistered(this)) EventBus.getDefault().unregister(this)
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun printId(event: CallEvent) {
        Toast.makeText(MainActivity.Context(), "${event.id}", Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EventbusappTheme {
        Greeting("Android")
    }
}