package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme

import android.media.MediaPlayer
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.R
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.MeditationExercise
import kotlinx.coroutines.delay

@Composable
fun MeditationScreen(
    onBack: () -> Unit
) {

    val beginnerExercises = listOf(
        MeditationExercise(
            "Body Scan",
            "5 mins",
            "Slowly focus attention from head to toe."
        ),
        MeditationExercise(
            "Mindful Sitting",
            "3 mins",
            "Sit comfortably and notice your breathing."
        ),
        MeditationExercise(
            "Gratitude Pause",
            "2 mins",
            "Think of three things you are grateful for."
        )
    )

    val breathingExercises = listOf(
        MeditationExercise(
            "4-7-8 Breathing",
            "3 mins",
            "Inhale 4 sec, hold 7 sec, exhale 8 sec."
        ),
        MeditationExercise(
            "Box Breathing",
            "4 mins",
            "Inhale 4, hold 4, exhale 4, hold 4."
        ),
        MeditationExercise(
            "Deep Belly Breathing",
            "5 mins",
            "Expand your stomach while inhaling."
        )
    )

    val sleepExercises = listOf(
        MeditationExercise(
            "Sleep Countdown",
            "5 mins",
            "Count backwards slowly from 100."
        ),
        MeditationExercise(
            "Progressive Relaxation",
            "7 mins",
            "Tense and relax each muscle group."
        ),
        MeditationExercise(
            "Calm Visualization",
            "5 mins",
            "Imagine a peaceful beach or forest."
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {

            IconButton(
                onClick = onBack,
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Icon(
                    painter = painterResource(R.drawable.back),
                    contentDescription = "Back"
                )
            }

            Text(
                text = "Meditation Exercises",
                modifier = Modifier.align(Alignment.Center),
                style = MaterialTheme.typography.displayMedium
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(R.drawable.medi),
                contentDescription = "App Logo",
                modifier = Modifier
                    .size(300.dp),
                contentScale = ContentScale.Fit
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        MeditationSection(
            title = "Beginner 🌱",
            exercises = beginnerExercises
        )

        MeditationSection(
            title = "Breathing 🌬️",
            exercises = breathingExercises
        )

        MeditationSection(
            title = "Sleep & Relax 😴",
            exercises = sleepExercises
        )
    }
}

@Composable
fun MeditationSection(
    title: String,
    exercises: List<MeditationExercise>
) {
    Column {

        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(exercises) { exercise ->
                MeditationCard(exercise)
            }
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun MeditationCard(
    exercise: MeditationExercise
) {

    var expanded by remember { mutableStateOf(false) }

    ElevatedCard(
        modifier = Modifier
            .width(240.dp)
            .animateContentSize(),
        onClick = {
            expanded = !expanded
        }
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = exercise.title,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = exercise.duration
            )

            if (expanded) {

                Spacer(Modifier.height(8.dp))

                Text(
                    text = exercise.instructions
                )

                Spacer(Modifier.height(8.dp))

                when (exercise.title) {

                    "4-7-8 Breathing",
                    "Box Breathing",
                    "Deep Belly Breathing" -> {

                        BreathingExercise()
                    }

                    else -> {

                        TimerExercise(
                            duration = exercise.duration
                                .substringBefore(" ")
                                .toInt() * 60,
                            completedText = "Exercise Completed 🎉"
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BreathingExercise() {

    var running by remember { mutableStateOf(false) }

    var phase by remember {
        mutableStateOf("Breathe In")
    }

    var scale by remember {
        mutableStateOf(0.7f)
    }

    val animatedScale by animateFloatAsState(
        targetValue = scale,
        label = ""
    )

    LaunchedEffect(running) {

        if (running) {

            repeat(5) {

                phase = "Breathe In"
                scale = 1.3f
                delay(4000)

                phase = "Hold"
                delay(2000)

                phase = "Breathe Out"
                scale = 0.7f
                delay(4000)
            }

            phase = "Completed 🎉"
            running = false
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {

        Box(
            modifier = Modifier
                .size((120 * animatedScale).dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = phase,
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                running = true
            },
            enabled = !running
        ) {
            Text("Start Breathing")
        }
    }
}

@Composable
fun TimerExercise(
    duration: Int,
    completedText: String
) {

    val context = LocalContext.current

    val calmPlayer = remember {
        try {
            MediaPlayer.create(context, R.raw.calm_sound)
        } catch (e: Exception) {
            null
        }
    }

    val finishPlayer = remember {
        try {
            MediaPlayer.create(context, R.raw.finish_sound)
        } catch (e: Exception) {
            null
        }
    }

    var timeLeft by remember {
        mutableStateOf(duration)
    }

    var running by remember {
        mutableStateOf(false)
    }

    var paused by remember {
        mutableStateOf(false)
    }

    var started by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(running, paused, timeLeft) {

        while (running && !paused && timeLeft > 0) {

            delay(1000)

            timeLeft--
        }

        if (timeLeft == 0) {

            running = false

            calmPlayer?.let {
                if (it.isPlaying) {
                    it.stop()
                }
            }

            finishPlayer?.start()
        }
    }

    DisposableEffect(Unit) {

        onDispose {

            calmPlayer?.release()
            finishPlayer?.release()
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {

        if (timeLeft > 0) {

            val minutes = timeLeft / 60
            val seconds = timeLeft % 60

            Text(
                text = String.format("%02d:%02d", minutes, seconds),
                style = MaterialTheme.typography.displayMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = {
                    timeLeft.toFloat() / duration.toFloat()
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Row {

                    when {

                        !started -> {

                            IconButton(
                                onClick = {

                                    started = true
                                    running = true
                                    paused = false

                                    calmPlayer?.let { player ->
                                        player.isLooping = true

                                        if (!player.isPlaying) {
                                            player.start()
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.start),
                                    contentDescription = "Play"
                                )
                            }
                        }

                        running && !paused -> {

                            IconButton(
                                onClick = {

                                    paused = true

                                    calmPlayer?.let {
                                        if (it.isPlaying) {
                                            it.pause()
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.pause),
                                    contentDescription = "Pause"
                                )
                            }
                        }

                        paused -> {

                            IconButton(
                                onClick = {

                                    running = true
                                    paused = false

                                    calmPlayer?.start()
                                }
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.resume),
                                    contentDescription = "Resume"
                                )
                            }
                        }
                    }
                }

                IconButton(
                    onClick = {

                        running = false
                        paused = false
                        started = false

                        timeLeft = duration

                        calmPlayer?.let {
                            try {
                                if (it.isPlaying) {
                                    it.pause()
                                }
                                it.seekTo(0)
                            } catch (e: Exception) {
                                it.reset()
                                // If it errored, we might need to re-create it, 
                                // but seeking to 0 is usually safer than stop/prepare
                            }
                        }
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.stop),
                        contentDescription = "Stop"
                    )
                }
            }

        } else {

            Text(
                text = completedText,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {

                    timeLeft = duration
                    running = false
                    paused = false
                }
            ) {
                Text("Restart")
            }
        }
    }
}

@Preview
@Composable
fun MeditationScreenPreview() {
    A209110_NurfarhanahBintiMislan_NazatulAini_Project2Theme(darkTheme = false) {
        MeditationScreen(
            onBack = {}
        )
    }
}