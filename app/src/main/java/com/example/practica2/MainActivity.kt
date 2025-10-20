package com.example.practica2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etTexto = findViewById<EditText>(R.id.etTexto)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnLeer = findViewById<Button>(R.id.btnLeer)
        val tvContenido = findViewById<TextView>(R.id.tvContenido)

        val nombreArchivo = "arc.txt"


        btnGuardar.setOnClickListener {
            val texto = etTexto.text.toString()

            try {
                val fileOutput: FileOutputStream = openFileOutput(nombreArchivo, MODE_PRIVATE)
                fileOutput.write(texto.toByteArray())
                fileOutput.close()
                Toast.makeText(this, "Texto guardado correctamente", Toast.LENGTH_SHORT).show()
                etTexto.text.clear()
            } catch (e: IOException) {
                e.printStackTrace()
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
            }
        }


        btnLeer.setOnClickListener {
            try {
                val fileInput: FileInputStream = openFileInput(nombreArchivo)
                val contenido = fileInput.bufferedReader().use { it.readText() }
                fileInput.close()
                tvContenido.text = contenido
                Toast.makeText(this, "Texto leído correctamente", Toast.LENGTH_SHORT).show()
            } catch (e: IOException) {
                e.printStackTrace()
                Toast.makeText(this, "Error al leer el archivo", Toast.LENGTH_SHORT).show()
            }
        }
    }
}