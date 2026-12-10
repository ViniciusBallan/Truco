package edu.utfpr.truco

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.utfpr.truco.database.DatabaseHandler
import edu.utfpr.truco.databinding.ActivityMainBinding
import edu.utfpr.truco.entity.Partida

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var banco: DatabaseHandler
    private var pontosNos = 0
    private var pontoEles = 0
    private var nomeNos = "Nós"
    private var nomeEles = "Eles"

    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val dados = result.data
        if (result.resultCode == RESULT_OK && dados != null) {
            nomeNos = dados.getStringExtra("nomeNos")?:nomeNos
            nomeEles = dados.getStringExtra("nomeEles")?:nomeEles

            binding.tvNos.text = nomeNos
            binding.tvEles.text = nomeEles
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        banco = DatabaseHandler(this)

        binding.btMaisUmNos.setOnClickListener {
            pontosNos = pontosNos + 1
            if(pontosNos > 12){
                pontosNos = 12
            }
            atualizarPlacar()
        }

        binding.btMaisTresNos.setOnClickListener {
            pontosNos = pontosNos + 3
            if(pontosNos > 12){
                pontosNos = 12
            }
            atualizarPlacar()
        }

        binding.btMaisUmNos.setOnLongClickListener {
            pontosNos = pontosNos - 1
            if(pontosNos < 0){
                pontosNos = 0
            }
            atualizarPlacar()
            true
        }

        binding.btMaisUmEles.setOnClickListener {
            pontoEles = pontoEles + 1
            if(pontoEles > 12){
                pontoEles = 12
            }
            atualizarPlacar()
        }

        binding.btMaisUmEles.setOnLongClickListener {
            pontoEles = pontoEles - 1
            if(pontoEles < 0){
                pontoEles = 0
            }
            atualizarPlacar()
            true
        }

        binding.btMaisTresEles.setOnClickListener {
            pontoEles = pontoEles + 3
            if(pontoEles > 12){
                pontoEles = 12
            }
            atualizarPlacar()
        }

        binding.btHistorico.setOnClickListener {
            val intent = Intent(this, HistoricoActivity::class.java)
            startActivity(intent)
        }

        binding.btNomesTimes.setOnClickListener {
            val intent = Intent(this, NomesTimesActivity::class.java)
            launcher.launch(intent)
        }


    }

    private fun atualizarPlacar() {
        binding.tvNosValor.text = pontosNos.toString()
        binding.tvElesValor.text = pontoEles.toString()
        verificarVencedor()
    }

    private fun verificarVencedor(){
        if(pontosNos == 12){
            salvarPartida(nomeNos, pontosNos, pontoEles)
        } else if (pontoEles == 12){
            salvarPartida(nomeEles, pontoEles, pontosNos)
        }
    }

    private fun salvarPartida(vencedor: String, pontosVencedor: Int, pontosPerdedor: Int){

        banco.inserirPartida(Partida(0, vencedor, pontosVencedor, pontosPerdedor))

        Toast.makeText(this, "$vencedor venceu a partida!", Toast.LENGTH_SHORT).show()

        pontosNos = 0
        pontoEles = 0
        atualizarPlacar()
    }




}