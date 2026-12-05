package com.kelompok.digitalsafe.ui.kuis

import androidx.compose.runtime.Composable
import com.kelompok.digitalsafe.ui.common.StubScreen

@Composable
fun QuizListScreen(
    onOpenQuiz: (String) -> Unit,
    onOpenHistory: () -> Unit,
    onAddQuiz: () -> Unit,
    onEditQuiz: (String) -> Unit
) = StubScreen("Kuis")

@Composable
fun QuizPlayScreen(quizId: String, onBack: () -> Unit) = StubScreen("Kerjakan Kuis")

@Composable
fun QuizHistoryScreen(onBack: () -> Unit) = StubScreen("Riwayat Kuis")

@Composable
fun QuizEditScreen(quizId: String?, onBack: () -> Unit) = StubScreen("Kelola Kuis")
