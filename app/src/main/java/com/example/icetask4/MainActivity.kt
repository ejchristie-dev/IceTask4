package com.example.weeklycharter

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.R
import com.example.icetask4.ResultActivity.ResultActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val mondaySpendingInput = findViewById<EditText>(R.id.mondaySpendingInput)
        val tuesdaySpendingInput = findViewById<EditText>(R.id.tuesdaySpendingInput)
        val wednesdaySpendingInput = findViewById<EditText>(R.id.wednesdaySpendingInput)
        val thursdaySpendingInput = findViewById<EditText>(R.id.thursdaySpendingInput)
        val fridaySpendingInput = findViewById<EditText>(R.id.fridaySpendingInput)
        val weeklyBudgetInput = findViewById<EditText>(R.id.weeklyBudgetInput)
        val analyzeBudgetButton = findViewById<Button>(R.id.analyzeBudgetButton)

        analyzeBudgetButton.setOnClickListener {

            if (
                mondaySpendingInput.text.toString().isEmpty() ||
                tuesdaySpendingInput.text.toString().isEmpty() ||
                wednesdaySpendingInput.text.toString().isEmpty() ||
                thursdaySpendingInput.text.toString().isEmpty() ||
                fridaySpendingInput.text.toString().isEmpty() ||
                weeklyBudgetInput.text.toString().isEmpty()
            ) {
                Toast.makeText(this, "Please enter all spending and budget values", Toast.LENGTH_SHORT).show()
            } else {

                val mondaySpending = mondaySpendingInput.text.toString().toDouble()
                val tuesdaySpending = tuesdaySpendingInput.text.toString().toDouble()
                val wednesdaySpending = wednesdaySpendingInput.text.toString().toDouble()
                val thursdaySpending = thursdaySpendingInput.text.toString().toDouble()
                val fridaySpending = fridaySpendingInput.text.toString().toDouble()
                val weeklyBudget = weeklyBudgetInput.text.toString().toDouble()

                val weeklySpendingArray = arrayOf(
                    mondaySpending,
                    tuesdaySpending,
                    wednesdaySpending,
                    thursdaySpending,
                    fridaySpending
                )

                var weeklyTotalSpending = 0.0
                var highestSpendingAmount = weeklySpendingArray[0]
                var lowestSpendingAmount = weeklySpendingArray[0]

                for (dailySpending in weeklySpendingArray) {
                    weeklyTotalSpending += dailySpending

                    if (dailySpending > highestSpendingAmount) {
                        highestSpendingAmount = dailySpending
                    }

                    if (dailySpending < lowestSpendingAmount) {
                        lowestSpendingAmount = dailySpending
                    }
                }

                val averageDailySpending = weeklyTotalSpending / weeklySpendingArray.size
                val budgetDifference = weeklyBudget - weeklyTotalSpending

                var budgetStatusMessage: String
                var spendingBehaviourMessage: String

                if (weeklyTotalSpending > weeklyBudget) {
                    budgetStatusMessage = "You have exceeded your weekly budget!"
                } else {
                    budgetStatusMessage = "You are within your weekly budget."
                }

                if (averageDailySpending > 100) {
                    spendingBehaviourMessage = "High daily spending detected."
                } else {
                    spendingBehaviourMessage = "Daily spending looks reasonable."
                }

                val intent = Intent(this, ResultActivity::class.java)

                intent.putExtra("weeklyTotalSpending", weeklyTotalSpending)
                intent.putExtra("averageDailySpending", averageDailySpending)
                intent.putExtra("highestSpendingAmount", highestSpendingAmount)
                intent.putExtra("lowestSpendingAmount", lowestSpendingAmount)
                intent.putExtra("budgetDifference", budgetDifference)
                intent.putExtra("budgetStatusMessage", budgetStatusMessage)
                intent.putExtra("spendingBehaviourMessage", spendingBehaviourMessage)

                startActivity(intent)
            }
        }
    }
}