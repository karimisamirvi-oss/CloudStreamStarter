package com.example.demo

import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.TvType
import com.lagradost.cloudstream3.SearchResponse

/** Generic placeholder. Replace with a lawful, non-restricted content source. */
class DemoProvider : MainAPI() {
    override var mainUrl = "https://example.com/"
    override var name = "Demo Provider"
    override var lang = "en"
    override val supportedTypes = setOf(TvType.Movie)
    override val hasMainPage = false

    override suspend fun search(query: String): List<SearchResponse> = emptyList()
}
