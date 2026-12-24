package com.alquranicruqyahhealing.poralekha.feature.library

import android.content.Context
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogParser
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRefresher
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogRepository
import com.alquranicruqyahhealing.poralekha.core.data.SettingsRepository
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import com.alquranicruqyahhealing.poralekha.core.net.SiteHttp
import com.alquranicruqyahhealing.poralekha.core.util.Clock

/**
 * Stub — owned by the library feature. Should fetch the site home page with [siteHttp], parse it
 * with [parser], save it with [repository] and record `lastCatalogRefreshAt`. The constructor is
 * the contract with AppContainer; keep its parameter list.
 */
@Suppress("unused")
class CatalogRefresherImpl(
    private val context: Context,
    private val parser: CatalogParser,
    private val repository: CatalogRepository,
    private val siteHttp: SiteHttp,
    private val settings: SettingsRepository,
    private val clock: Clock,
) : CatalogRefresher {
    override suspend fun refresh(): Result<Catalog> =
        Result.failure(UnsupportedOperationException("Catalog refresh is not implemented yet"))
}
