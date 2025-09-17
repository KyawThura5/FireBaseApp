package com.example.firebaseapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firebaseapp.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.database.database

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val database = Firebase.database
        val myRef = database.getReference("message")
        Log.d("MainActivity", "Database ref: $myRef")

        binding.btnUpload.setOnClickListener {
            myRef.setValue("Hello, World!")
                .addOnSuccessListener {
                    binding.tvDisplay.text="Successfully Uploaded!"
                    Log.d("MainActivity", "Upload success!")
                }
                .addOnFailureListener {
                    error ->
                    Toast.makeText(this,"Fail $error", Toast.LENGTH_LONG).show()
                }

        }
        val user1 = User("Kyaw Thura","kyaw@gmail.com")
        val user2 = User("Mg Mg","mgmg@gmail.com")
        val user3 = User("Soe Soe","soesoe@gmail.com")
        val user4 = User("Ko Ko","koko@gmail.com")

        val userList = listOf(user1,user2,user3,user4);
        val userReference = database.getReference("users")

        binding.btnUserUpload.setOnClickListener {

            for (user in userList) {
                val id = userReference.push().key
                if (id != null) {
                    userReference.child(id).setValue(user)
                        .addOnSuccessListener {
                            binding.tvDisplay.text =
                                "Successfully Uploaded:" + userList.size +" Users."
                        }
                        .addOnFailureListener { error ->
                            Toast.makeText(this, "Fail $error ", Toast.LENGTH_LONG).show()
                        }
                }
            }
        }
    }
}