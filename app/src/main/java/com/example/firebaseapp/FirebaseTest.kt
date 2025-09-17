package com.example.firebaseapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.database.database

class FirebaseTest : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Use a minimal TextView so layout is not an issue
        val databaseRef = Firebase.database.getReference("vpn_test")
        Log.d("MainActivity", "Database ref: $databaseRef")
        Log.d("FirebaseTest", "Attempting to write to Firebase...")

        databaseRef.setValue("Testing connection")
            .addOnSuccessListener {
                Log.d("FirebaseTest", "SUCCESS: Able to write to Firebase!")
            }
            .addOnFailureListener { error ->
                Log.e("FirebaseTest", "FAILURE: Cannot write to Firebase", error)
            }
    }
}