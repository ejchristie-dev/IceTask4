package com.example.icetask4.ResultActivity

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.icetask4.R

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val budgetResultText = findViewById<TextView>(R.id.budgetResultText)

        val weeklyTotalSpending = intent.getDoubleExtra("weeklyTotalSpending", 0.0)
        val averageDailySpending = intent.getDoubleExtra("averageDailySpending", 0.0)
        val highestSpendingAmount = intent.getDoubleExtra("highestSpendingAmount", 0.0)
        val lowestSpendingAmount = intent.getDoubleExtra("lowestSpendingAmount", 0.0)
        val budgetDifference = intent.getDoubleExtra("budgetDifference", 0.0)
        val budgetStatusMessage = intent.getStringExtra("budgetStatusMessage")
        val spendingBehaviourMessage = intent.getStringExtra("spendingBehaviourMessage")

        budgetResultText.text = """
            Weekly Total Spending: $weeklyTotalSpending
            Average Daily Spending: $averageDailySpending
            Highest Spending Amount: $highestSpendingAmount
            Lowest Spending Amount: $lowestSpendingAmount
            Budget Difference: $budgetDifference
            
            $budgetStatusMessage
            $spendingBehaviourMessage
        """.trimIndent()
    }
}