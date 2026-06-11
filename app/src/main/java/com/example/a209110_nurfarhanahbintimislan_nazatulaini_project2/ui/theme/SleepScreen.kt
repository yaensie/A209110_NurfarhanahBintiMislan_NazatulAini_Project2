package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme

import android.app.TimePickerDialog
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.util.*
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.R

@Composable
fun SleepScreen(
    onSave: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    var sleepTime by remember { mutableStateOf("") }
    var wakeTime by remember { mutableStateOf("") }

    val calendar = Calendar.getInstance()

    val sleepPicker = TimePickerDialog(
        context,
        { _, hour, minute ->
            sleepTime = String.format("%02d:%02d", hour, minute)
        },
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        true
    )

    val wakePicker = TimePickerDialog(
        context,
        { _, hour, minute ->
            wakeTime = String.format("%02d:%02d", hour, minute)
        },
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        true
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        // 🔝 Custom Top Bar
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    painter = painterResource(R.drawable.back),
                    contentDescription = "Back"
                )
            }

            Spacer(Modifier.width(8.dp))

            Text(
                "Sleep Tracker",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        Spacer(Modifier.height(16.dp))

        Image(
            painter = painterResource(R.drawable.sleepduck),
            contentDescription = "Sleepy Logo",
            modifier = Modifier.fillMaxWidth()
                .size(300.dp)
                .padding(bottom = 12.dp),
            contentScale = ContentScale.Fit
        )

        Button(
            onClick = { sleepPicker.show() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (sleepTime.isEmpty()) "Select Sleep Time" else "Sleep: $sleepTime")
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { wakePicker.show() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (wakeTime.isEmpty()) "Select Wake Time" else "Wake: $wakeTime")
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                onSave(sleepTime, wakeTime) // ✅ FIXED
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = sleepTime.isNotEmpty() && wakeTime.isNotEmpty()
        ) {
            Text("Save Sleep Log")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun SleepScreenPreview() {
    A209110_NurfarhanahBintiMislan_NazatulAini_Project2Theme {
        SleepScreen(
            onSave = { _, _ -> },
            onBack = {}
        )
    }
}