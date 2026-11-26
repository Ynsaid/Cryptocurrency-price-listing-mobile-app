package com.example.cryptocurrencyapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cryptocurrencyapp.data.Coin
import com.example.cryptocurrencyapp.data.CoinRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CoinsUiState(
    val isLoading: Boolean = false,
    val coins: List<Coin> = emptyList(),
    val bitcoinPrices: List<Double> = emptyList(),
    val isBitcoinChartLoading: Boolean = false,
    val errorMessage: String? = null,
    val searchQuery: String = ""
)

class CoinsViewModel(
    private val repository: CoinRepository = CoinRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(CoinsUiState())
    val uiState: StateFlow<CoinsUiState> = _uiState.asStateFlow()

    init {
        loadCoins()
        loadBitcoinChart()
    }

    fun loadCoins() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            val coins = repository.getCoins()

            if (coins.isEmpty()) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "تعذر تحميل البيانات. تحقق من الإنترنت وحاول مجددًا."
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        coins = coins,
                        errorMessage = null
                    )
                }
            }
        }
    }

    fun loadBitcoinChart() {
        viewModelScope.launch {
            _uiState.update { it.copy(isBitcoinChartLoading = true) }
            val prices = repository.getBitcoinPrices()
            _uiState.update {
                it.copy(
                    bitcoinPrices = prices,
                    isBitcoinChartLoading = false
                )
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update {
            it.copy(searchQuery = query)
        }
    }
}
