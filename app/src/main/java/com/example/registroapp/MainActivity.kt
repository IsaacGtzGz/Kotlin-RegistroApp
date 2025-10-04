package com.example.registroapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    // Listar para guardar usuarios en memoria
    private val userList = mutableListOf<User>()
    // Adaptador que conecta los datos con el ListView
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias a las vistas
        val usernameEditText = findViewById<EditText>(R.id.editTextUsername)
        val emailEditText = findViewById<EditText>(R.id.editTextEmail)
        val passwordEditText = findViewById<EditText>(R.id.editTextPassword)
        val registerButton = findViewById<Button>(R.id.buttonRegister)
        val userListView = findViewById<ListView>(R.id.listViewUsers) // <- La referencia a nuestra lista visual

        // Configuración del adaptador
        // Inicialización del adaptador vacío conectando al ListView
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mutableListOf<String>())
        userListView.adapter = adapter

        // Configurar el clic del botón
        registerButton.setOnClickListener {
            val username = usernameEditText.text.toString()
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            if (username.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                // Creamos un nuevo objeto de usuario
                val newUser = User(username, email)
                // Lo añadimos a nuestra lista de datos
                userList.add(newUser)

                // Actualizamos la lista que se ve en pantalla
                updateListView()

                Toast.makeText(this, "Usuario $username registrado", Toast.LENGTH_SHORT).show()

                // Limpiamos los campos para el siguiente registro
                usernameEditText.text.clear()
                emailEditText.text.clear()
                passwordEditText.text.clear()

            } else {
                Toast.makeText(this, "Por favor, llena todos los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateListView() {
        // Mapeamos nuestra lista de objetos User a una lista de Strings para mostrar
        val userDisplayList = userList.map { "Usuario: ${it.username} | Email: ${it.email}" }
        // Limpiamos el adaptador de datos viejos
        adapter.clear()
        // Añadimos la nueva lista actualizada
        adapter.addAll(userDisplayList)
        // Notificamos al adaptador que los datos han cambiado para que refresque la vista
        adapter.notifyDataSetChanged()
    }
}

// Asegúrate de que esta clase de datos esté aquí, fuera de la clase MainActivity
data class User(val username: String, val email: String)

