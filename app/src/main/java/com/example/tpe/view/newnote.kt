package com.example.tpe.view

import com.example.tpe.model.Note
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class NotesView : ViewModel() {

    // Liste observable de notes
    private val _notes = mutableStateListOf<Note>()
    val notes: List<Note> get() = _notes

    private var nextId = 1

    // Ajouter une note
    fun ajouterNote(titre: String, contenu: String, categorie: String) {
        _notes.add(Note(id = nextId++, titre = titre, contenu = contenu, categorie = categorie))
    }

    // Supprimer une note
    fun supprimerNote(note: Note) {
        _notes.remove(note)
    }
}
