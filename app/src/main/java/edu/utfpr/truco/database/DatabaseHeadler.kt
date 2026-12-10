package edu.utfpr.truco.database

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import edu.utfpr.truco.entity.Partida

class DatabaseHandler(context: Context) : SQLiteOpenHelper(context, "truco.db", null, 1) {

    override fun onCreate(banco: SQLiteDatabase?) {
        banco?.execSQL(
            "CREATE TABLE IF NOT EXISTS partidas " +
                    "(_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "vencedor TEXT, " +
                    "pontosVencedor INTEGER, " +
                    "pontosPerdedor INTEGER)"
        )
    }

    override fun onUpgrade(banco: SQLiteDatabase?, p1: Int, p2: Int) {
        banco?.execSQL("DROP TABLE IF EXISTS partidas")
        onCreate(banco)
    }

    fun inserirPartida(partida: Partida) {
        val banco = this.writableDatabase

        val registro = ContentValues()
        registro.put("vencedor", partida.vencedor)
        registro.put("pontosVencedor", partida.pontosVencedor)
        registro.put("pontosPerdedor", partida.pontosPerdedor)


        banco.insert("partidas", null, registro)
    }

    fun listarPartidas(): MutableList<Partida> {

        val banco = this.writableDatabase
        val registros: Cursor = banco.query("partidas", null, null,null, null, null, null)
        val saida = mutableListOf<Partida>()

        while (registros.moveToNext()){
            val partida = Partida(
                registros.getInt(ID),
                registros.getString(VENCEDOR),
                registros.getInt(PONTOSVENCEDOR),
                registros.getInt(PONTOSPERDEDOR)
            )
            saida.add(partida)
        }
        return saida;
    }

    fun zerarHistorico() {
        val banco = this.writableDatabase
        banco.delete("partidas", null, null)
    }

    fun apagarPartida(id: Int){
        val banco = this.writableDatabase
        banco.delete("partidas", "_id = $id", null)
    }



    companion object {
        private const val ID = 0
        private const val VENCEDOR = 1
        private const val PONTOSVENCEDOR = 2
        private const val PONTOSPERDEDOR = 3
    }
}