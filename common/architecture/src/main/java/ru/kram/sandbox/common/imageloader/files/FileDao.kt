package ru.kram.sandbox.common.imageloader.files

import kotlinx.coroutines.flow.Flow

interface KramFile

data class KramVideoFile(
    val localPath: String?,
    val title: String,
    val id: Int,
)

enum class KramFileState {
    ReadyToUse,
    Deleted,
}

interface FileDao {

    fun getAll(): Flow<Int>

    fun putAll(files: List<Int>)
}