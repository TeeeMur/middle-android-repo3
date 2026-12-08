package ru.yandex.architectureproject.domain

import kotlinx.coroutines.delay
import ru.yandex.architectureproject.data.repository.TaskRepository
import kotlin.time.Duration.Companion.seconds

const val DELETE_AFTER_COMPLETE_DELAY = 10

class CompleteTaskUseCase(
    private val repository: TaskRepository,
) {
    suspend operator fun invoke(taskId: Int) {
        repository.completeTask(taskId)
        // TODO: Здесь будет автоудаление задачи
        delay(DELETE_AFTER_COMPLETE_DELAY.seconds)
        repository.deleteTask(taskId)
    }
}
