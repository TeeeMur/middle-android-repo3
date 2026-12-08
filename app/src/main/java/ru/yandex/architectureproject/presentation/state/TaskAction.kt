package ru.yandex.architectureproject.presentation.state

sealed interface TaskAction {
    // TODO: Здесь должны быть действия (загрузка заданий, добавление задания, обновление статуса задания (сделано/не сделано) и удаление задания)
    data object LoadTaskList : TaskAction
    data class AddTask(val text: String) : TaskAction
    data class UpdateTask(val id: Int, val isDone: Boolean) : TaskAction
    data class DeleteTask(val id: Int) : TaskAction
}
