package com.example.smartmedicinereminder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MedicineReminderApp()
        }
    }
}

@Composable
fun MedicineReminderApp() {

    var medicineName by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var reminderText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = "Smart Medicine Reminder",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Medicine Name
        OutlinedTextField(
            value = medicineName,
            onValueChange = { medicineName = it },
            label = { Text("Enter Medicine Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Time Input
        OutlinedTextField(
            value = time,
            onValueChange = { time = it },
            label = { Text("Enter Time (HH:MM AM/PM)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Button
        Button(
            onClick = {
                if (medicineName.isNotEmpty() && time.isNotEmpty()) {
                    reminderText = "Next dose of $medicineName at $time"
                }
            },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Set Reminder")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Result Text
        Text(text = reminderText)
    }
}