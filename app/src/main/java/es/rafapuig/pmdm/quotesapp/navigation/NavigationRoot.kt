package es.rafapuig.pmdm.quotesapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import es.rafapuig.pmdm.quotesapp.data.QuoteManager
import es.rafapuig.pmdm.quotesapp.presentation.screens.AboutScreen
import es.rafapuig.pmdm.quotesapp.presentation.screens.quote_details.QuoteDetailsScreen
import es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list.QuoteListScreen

@Composable
fun NavigationRoot(modifier: Modifier = Modifier) {

    val backStack =
        rememberNavBackStack(
            QuoteListScreenKey
        )

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        entryProvider = entryProvider {

            entry<QuoteDetailsScreenKey> { key ->
                QuoteDetailsScreen(
                    QuoteManager.getQuoteById(key.quoteId)
                )
            }

            entry<QuoteListScreenKey> {
                QuoteListScreen(
                    quotes = QuoteManager.quotes,
                    onRandomQuote = {},
                    onQuoteSelected = {
                        backStack += QuoteDetailsScreenKey(it.id)
                    },
                    onAbout = { backStack += AboutScreenKey }
                )
            }

            entry<AboutScreenKey> {
                AboutScreen(
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}