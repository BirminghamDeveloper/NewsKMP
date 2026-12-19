package com.example.newskmp.data.remote.mapper

import com.example.newskmp.data.remote.entity.ArticleDto
import com.example.newskmp.data.remote.entity.NewsSourceDto
import com.example.newskmp.domain.entity.Article
import com.example.newskmp.domain.entity.NewsSource

fun NewsSourceDto.toDomain(): NewsSource{
    return NewsSource(
        id = this.id,
        name = this.name,
        description = this.description,
        url = this.url,
        category = this.category
    )
}

fun ArticleDto.toDomain(): Article{
    return Article(
        sourceId = sourceId,
        sourceName = sourceName,
        author = author,
        title = title,
        description = description,
        url = url,
        imageUrl = imageUrl,
        publishedAt = publishedAt,
        content = content
    )
}