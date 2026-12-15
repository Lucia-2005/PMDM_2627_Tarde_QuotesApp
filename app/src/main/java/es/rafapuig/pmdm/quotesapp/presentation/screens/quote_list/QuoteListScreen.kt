package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteListParameterProvider
import es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list.components.FilteredQuoteList
import es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list.components.QuotesTopAppBar
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteListScreen(
    quotes: List<Quote>,
    modifier: Modifier = Modifier,
    onQuoteSelected: (Quote) -> Unit = {},
    onRandomQuote: () -> Unit = {},
    onAbout: () -> Unit = {}
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    var toggleFilterFavorites by rememberSaveable { mutableStateOf(false) }
    var toggleSearchBar by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        modifier = modifier
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            QuotesTopAppBar(
                scrollBehavior = scrollBehavior,
                isFavoriteOn = toggleFilterFavorites,
                onFavorite = { toggleFilterFavorites = !toggleFilterFavorites },
                onSearch = { toggleSearchBar = !toggleSearchBar },
                onAbout = onAbout
            )
        }
    ) { innerPadding ->
        FilteredQuoteList(
            modifier = Modifier.padding(innerPadding),
            quotes = quotes,
            isSearchBarVisible = toggleSearchBar,
            onQuoteSelected = onQuoteSelected
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun QuoteListScreenPreview(
    @PreviewParameter(
        QuoteListParameterProvider::class
    ) quotes: List<Quote>
) {
    QuotesAppTheme(darkTheme = true) {
        QuoteListScreen(quotes)
    }
}