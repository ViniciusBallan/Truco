package edu.utfpr.truco.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageButton
import android.widget.TextView
import edu.utfpr.truco.R
import edu.utfpr.truco.database.DatabaseHandler
import edu.utfpr.truco.entity.Partida

class PartidaAdapter(val context: Context, val registros: MutableList<Partida>) : BaseAdapter() {
    override fun getCount(): Int {
        return registros.size
    }

    override fun getItem(pos: Int): Any? {
        return registros.get(pos)
    }

    override fun getItemId(pos: Int): Long {
        return registros.get(pos).id.toLong()
    }

    override fun getView(pos: Int, p1: View?, p2: ViewGroup?): View? {
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val elementoLista = inflater.inflate(R.layout.elemento_partida, null)
        val tvPartida = elementoLista.findViewById<TextView>(R.id.tvPartidaElementoLista)
        val partida = registros.get(pos)
        tvPartida.text = "${partida.vencedor} venceu - ${partida.pontosVencedor} x ${partida.pontosPerdedor}"

        val btExcluir = elementoLista.findViewById<ImageButton>(R.id.btExcluirElementoLista)

        btExcluir.setOnClickListener {
            val banco = DatabaseHandler(context)
            banco.apagarPartida(partida.id)
            registros.remove(partida)
            notifyDataSetChanged()
        }
        return elementoLista
    }

}