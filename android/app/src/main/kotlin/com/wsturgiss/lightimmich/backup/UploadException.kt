package com.wsturgiss.lightimmich.backup

import java.io.IOException

class UploadException(
    val code: String,
    override val message: String,
    val retryable: Boolean,
    val retryAfterMillis: Long? = null,
) : IOException(message)
