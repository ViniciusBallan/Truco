package edu.utfpr.truco

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.utfpr.truco.databinding.ActivityNomesTimesBinding

class NomesTimesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNomesTimesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityNomesTimesBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btConfirmarNomes.setOnClickListener {

            val nome1 = binding.etNos.text.toString().trim()
            val nome2 = binding.etEles.text.toString().trim()

            if (nome1.isEmpty() || nome2.isEmpty()) {
                Toast.makeText(this, "Informe os dois nomes!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val retorno = Intent()
            retorno.putExtra("nomeNos", nome1)
            retorno.putExtra("nomeEles", nome2)

            setResult(RESULT_OK, retorno)
            finish()
        }
    }
}