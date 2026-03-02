package com.example.recyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.recyclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding


    val names = listOf<String>(
        "Amit", "Rahim", "Karim", "Hasan", "Rafi", "Sakib", "Tamim", "Nayeem", "Arif", "Imran",
        "Siam", "Fahim", "Ratul", "Mahmud", "Shuvo", "Tanvir", "Asif", "Rubel", "Jahid", "Nazmul",
        "Saiful", "Mithun", "Alamin", "Rakib", "Parvez", "Shakil", "Hridoy", "Sabbir", "Masum", "Foysal",
        "Nabil", "Arafat", "Mehedi", "Rony", "Biplob", "Jony", "Sohel", "Kawsar", "Sumon", "Anik",
        "Akash", "Niloy", "Rashed", "Tareq", "Mamun", "Salman", "Omar", "Ibrahim", "Yasin", "Adnan",
        "Daniel", "David", "John", "Michael", "Robert", "James", "William", "Joseph", "Thomas", "Charles",
        "Christopher", "Matthew", "Anthony", "Mark", "Paul", "Steven", "Andrew", "Joshua", "Kevin", "Brian",
        "George", "Edward", "Ronald", "Timothy", "Jason", "Jeffrey", "Ryan", "Jacob", "Gary", "Nicholas"
    )


    lateinit var ad: NameAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        ad = NameAdapter()

        ad.submitList(names)

        binding.recyclerView.adapter = ad

    }
}