package com.example.meudecimoprimeiro_software

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {
    private val _nome = MutableLiveData<String>()
    val nome: LiveData<String> = _nome
    private val _email = MutableLiveData<String>()
    val email: LiveData<String> = _email
    private val _telefone = MutableLiveData<String>()
    val telefone: LiveData<String> = _telefone

    fun atualizarDados(n: String, e: String, t: String) {
        _nome.value = n
        _email.value = e
        _telefone.value = t
    }
}