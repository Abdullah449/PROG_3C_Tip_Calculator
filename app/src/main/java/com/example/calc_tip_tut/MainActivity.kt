package com.example.calc_tip_tut

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.calc_tip_tut.ui.theme.Calc_Tip_TutTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val billInput = findViewById<EditText>(R.id.editTextText)
        val tipInput = findViewById<EditText>(R.id.editTextText2)

        val calcButton = findViewById<Button>(R.id.button)
        val splitButton = findViewById<Button>(R.id.button2)

        val result = findViewById<TextView>(R.id.tvTipAmount)


        // 2. calc tip
        calcButton.setOnClickListener {
        val billText = billInput.text.toString()
        val tipText = tipInput.text.toString()

        //check for missing fields
        if(billText != null && tipText != null){

            //calc tip
            val billAmount = billText.toDouble()
            val tipPercent = tipText.toDouble()

            val tipAmount = billAmount*(tipPercent/100)

            //result
            result.text = "Tip amount : R%.2f".format(tipAmount)
        }
        else{
            result.text = "Please enter all fields"
            }
        }

        splitButton.setOnClickListener {
            val intent = Intent(this, SplitTipActivity::class.java)
            startActivity(intent)
        }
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
    Calc_Tip_TutTheme {
        Greeting("Android")
    }
}