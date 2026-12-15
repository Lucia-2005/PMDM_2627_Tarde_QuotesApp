package es.rafapuig.pmdm.quotesapp.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object AboutScreenKey : NavKey

@Serializable
data object QuoteListScreenKey : NavKey

@Serializable
data class QuoteDetailsScreenKey(val quoteId: Int) : NavKey