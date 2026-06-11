package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme

import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.R
import java.io.File
import coil.compose.rememberAsyncImagePainter

@Composable
fun JournalScreen(
    username: String,
    mood: String,
    onSave: (String, String, Uri?) -> Unit,
    onBack: () -> Unit,   // ✅ add back action
    onHome: () -> Unit
) {
    var topicText by remember { mutableStateOf(TextFieldValue("")) }
    var journalText by remember { mutableStateOf(TextFieldValue("")) }
    var savedMessage by remember { mutableStateOf("") }

    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    val context = LocalContext.current

    val photoFile = remember {
        File(
            context.cacheDir,
            "journal_photo.jpg"
        )
    }

    val photoUri = remember {
        FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            photoFile
        )
    }

    val cameraLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.TakePicture()
        ) { success ->

            if (success) {
                imageUri = photoUri
            }
        }
//
//    val cameraLauncher =
//        rememberLauncherForActivityResult(
//            contract = ActivityResultContracts.TakePicturePreview()
//        ) { bitmap ->
//
//            // we'll handle image later
//        }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        // MAIN CARD
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp).verticalScroll(rememberScrollState())
                ) {

                    Image(
                        painter = painterResource(R.drawable.peek),
                        contentDescription = "Peek Logo",
                        modifier = Modifier.fillMaxWidth()
                            .size(300.dp)
                            .padding(bottom = 12.dp),
                        contentScale = ContentScale.Fit
                    )

                    Text(
                        text = "Hello $username",
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Mood today: $mood",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Topic: ",
                        style = MaterialTheme.typography.displayMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = topicText,
                        onValueChange = { topicText = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Whats today topic ?") },
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    Button(
                        onClick = {
                            cameraLauncher.launch(photoUri)
                        }
                    ) {
                        Text("Take Photo")
                    }

                    imageUri?.let { uri ->

                        Spacer(modifier = Modifier.height(12.dp))

                        Image(
                            painter = rememberAsyncImagePainter(uri),
                            contentDescription = "Journal Photo",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Write Your Journal:",
                        style = MaterialTheme.typography.displayMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = journalText,
                        onValueChange = { journalText = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        placeholder = {
                            Text("How was your day today?")
                        },
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            if (topicText.text.isNotBlank() && journalText.text.isNotBlank()) {
                                onSave(topicText.text, journalText.text, imageUri)
                                savedMessage = "Journal saved"
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Save Journal")
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    if (savedMessage.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = savedMessage,
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

        IconButton(
            onClick = onBack,
            modifier = Modifier
                .padding(12.dp)
                .align(Alignment.TopStart)
        ) {
            Icon(
                painter = painterResource(R.drawable.back),
                contentDescription = "Back"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun JournalScreenPreview() {
    A209110_NurfarhanahBintiMislan_NazatulAini_Project2Theme {
        JournalScreen(
            username = stringResource(R.string.nameOwner),
            mood = "",
            onSave = { _, _, _ -> },
            onBack = {},   // preview no action
            onHome = {}
        )
    }
}