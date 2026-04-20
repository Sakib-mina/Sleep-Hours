package com.helaluddin.sleephours

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.helaluddin.sleephours.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.apply {
            // Calculate Button Logic
            btnCalculate.setOnClickListener {
                val ageInput = etAge.text.toString()

                if (ageInput.isEmpty()) {
                    etAge.error = "Please enter age"
                    return@setOnClickListener
                }

                val age = ageInput.toInt()
                calculateSleep(age)
                hideKeyboard()
            }

            // Settings Button Navigation
            btnSettings.setOnClickListener {
                val intent = Intent(this@DashboardActivity, SettingsActivity::class.java)
                startActivity(intent)
                // Smooth slide transition
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            }
        }
    }

    private fun calculateSleep(age: Int) {
        val sleepResult = when (age) {
            in 0..0 -> SleepData("14-17h", "Newborn (0-3m)", "Essential for brain development and growth.")
            in 1..1 -> SleepData("12-15h", "Infant (4-11m)", "Helps in physical growth and emotional regulation.")
            in 2..2 -> SleepData("11-14h", "Toddler (1-2y)", "Critical for motor skills and language learning.")
            in 3..5 -> SleepData("10-13h", "Preschooler (3-5y)", "Boosts creativity, social skills, and immune health.")
            in 6..13 -> SleepData("9-11h", "School-age (6-13y)", "Improves concentration, memory, and school performance.")
            in 14..17 -> SleepData("8-10h", "Teenager (14-17y)", "Regulates hormones and emotional stability.")
            in 18..25 -> SleepData("7-9h", "Young Adult (18-25y)", "Essential for mental health and metabolic function.")
            in 26..64 -> SleepData("7-8h", "Adult (26-64y)", "Prevents heart disease and maintains daily energy.")
            in 65..110 -> SleepData("6-7h", "Senior (65+y)", "Supports cognitive health and cellular repair.")
            else -> SleepData("7-9h", "Consult Doctor", "Please enter a valid age for medical advice.")
        }
        updateUI(sleepResult)
    }

    private fun updateUI(data: SleepData) {
        binding.apply {
            layoutPlaceholder.visibility = View.GONE
            cardResult.visibility = View.VISIBLE

            cardResult.alpha = 0f
            cardResult.translationY = 50f
            cardResult.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(600)
                .start()

            tvSleepRange.text = data.range
            tvRecommendation.text = data.message


            etAge.clearFocus()
        }
    }

    private fun hideKeyboard() {
        val view = this.currentFocus
        if (view != null) {
            val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    data class SleepData(
        val range: String,
        val message: String,
        val tip: String
    )
}