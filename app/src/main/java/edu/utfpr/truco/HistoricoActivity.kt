package edu.utfpr.truco

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.utfpr.truco.adapter.PartidaAdapter
import edu.utfpr.truco.database.DatabaseHandler
import edu.utfpr.truco.databinding.ActivityHistoricoBinding

class HistoricoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoricoBinding
    private lateinit var banco: DatabaseHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHistoricoBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        banco = DatabaseHandler(this)

        carregarLista()

        binding.btZerar.setOnClickListener {
            banco.zerarHistorico()
            carregarLista()
            Toast.makeText(this, "Histórico zerado!", Toast.LENGTH_SHORT).show()
        }

        binding.btVoltar.setOnClickListener {
            finish()
        }
    }

    private fun carregarLista() {
        val partidas = banco.listarPartidas()
        val adapter = PartidaAdapter(this, partidas)
        binding.lvPartidas.adapter = adapter
    }
}
