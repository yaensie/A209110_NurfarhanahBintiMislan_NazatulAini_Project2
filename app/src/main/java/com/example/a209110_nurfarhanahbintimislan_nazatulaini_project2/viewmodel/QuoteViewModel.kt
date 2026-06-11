package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data.QuoteRetrofitInstance
import kotlinx.coroutines.launch

class QuoteViewModel : ViewModel() {

    var quote by mutableStateOf("Loading quote...")
        private set

    var author by mutableStateOf("")
        private set

    init {
        fetchRandomQuote()
    }


    fun fetchRandomQuote() {

        viewModelScope.launch {

            try {

                val response =
                    QuoteRetrofitInstance.api.getQuote()

                quote = response.quote
                author = response.author

            } catch (e: Exception) {

                quote = e.message ?: "Unknown Error"
                author = "Error"
            }
        }
    }
}