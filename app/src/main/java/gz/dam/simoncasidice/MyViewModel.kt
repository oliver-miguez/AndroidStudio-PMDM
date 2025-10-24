package gz.dam.simoncasidice

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MyViewModel() : ViewModel() {

    var _numbers = mutableStateOf(0) // variable privada mutable que almacena un número entero

    var _puntuacion = MutableLiveData(0)
    val puntuacion: MutableLiveData<Int> = _puntuacion

    // inicializa el ViewModel

    // constructor
    init {
        Log.d("ViewModel", "ViewModel Iniciada correctamente")
    }

    // Crea un número random entero
    fun crearRandom(){
        _numbers.value = (0..3).random() // asigna un valor aleatorio entre 0 y 3 a la variable _numbers
        Log.d("ViewModel", "Numero creado ${_numbers.value}")
        actualizarNumero(_numbers.value) // Actualiza el número en el singleton
    }

    // Actualiza el número
    fun actualizarNumero(numero: Int){
        Log.d("ViewModel", "Actualizamos número")
        Datos.numero = numero // Asigna al singleton el nuevo valor de numero
    }
    /**
     * comprobar si el boton pulsado es el correcto
     * @param ordinal: Int numero de boton pulsado
     * @return Boolean si coincide TRUE, si no FALSE
     */
    fun comprobar(ordinal: Int): Boolean {
        Log.d("ViewModel", "comprobamos")
        return if (ordinal == Datos.numero) {
            Log.d("ViewModel", "es correcto")
            _puntuacion.value = (_puntuacion.value ?: 0) + 1
            Log.d("ViewModel", "Puntuación actual: ${_puntuacion.value}")
            true
        } else {
            Log.d("ViewModel", "no es correcto")

            val puntuacionActual = _puntuacion.value ?: 0
            if (puntuacionActual > 0) {
                _puntuacion.value = puntuacionActual - 1
            }
            false
        }
    }



}

