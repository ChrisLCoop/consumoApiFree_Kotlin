package com.christianlimas.consumoapifree.repository

import com.christianlimas.consumoapifree.api.PersonajesApi
import com.christianlimas.consumoapifree.model.ListaPersonajes
import javax.inject.Inject

class PersonajesRepository @Inject constructor(
    private val personajesApi: PersonajesApi
) {
    suspend fun getPersonajes() : ListaPersonajes{
        return personajesApi.getPersonajes()
    }
}