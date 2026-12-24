package com.alquranicruqyahhealing.poralekha.core.catalog

import com.alquranicruqyahhealing.poralekha.core.model.Catalog

/**
 * Downloads the site's home page, parses it and saves it through [CatalogRepository.save].
 * Implemented by feature/library/CatalogRefresherImpl.
 */
interface CatalogRefresher {
    /** Never throws: failures (offline, Vercel checkpoint, parse error) come back as a failed Result. */
    suspend fun refresh(): Result<Catalog>
}
