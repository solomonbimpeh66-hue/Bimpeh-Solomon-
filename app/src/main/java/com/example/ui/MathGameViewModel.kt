package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.MathDatabase
import com.example.data.Progress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

data class MathPuzzle(
    val question: String,
    val options: List<Int>,
    val correctAnswer: Int
)

class MathGameViewModel(private val db: MathDatabase) : ViewModel() {
    private val _puzzle = MutableStateFlow(generatePuzzle())
    val puzzle: StateFlow<MathPuzzle> = _puzzle

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score

    fun generatePuzzle(): MathPuzzle {
        val a = Random.nextInt(1, 10)
        val b = Random.nextInt(1, 10)
        val answer = a + b
        val options = mutableSetOf(answer)
        while (options.size < 4) {
            options.add(Random.nextInt(2, 20))
        }
        return MathPuzzle("$a + $b", options.toList().shuffled(), answer)
    }

    fun submitAnswer(answer: Int) {
        if (answer == _puzzle.value.correctAnswer) {
            _score.value += 10
            viewModelScope.launch {
                db.progressDao().insertProgress(
                    Progress(userId = "child_1", score = _score.value, level = 1, lastPlayed = System.currentTimeMillis())
                )
            }
        }
        _puzzle.value = generatePuzzle()
    }
}
