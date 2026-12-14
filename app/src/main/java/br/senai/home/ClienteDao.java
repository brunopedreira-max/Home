package br.senai.home;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class ClienteDao {

    private final DbHelper dbHelper;

    public ClienteDao(Context context) {
        this.dbHelper = new DbHelper(context);
    }

    public void adicionar(Cliente cliente) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        try {
            ContentValues valores = new ContentValues();
            valores.put(DbHelper.NOME, cliente.getNome());
            valores.put(DbHelper.EMAIL, cliente.getEmail());
            valores.put(DbHelper.NUMERO, cliente.getNumero());

            db.insert(DbHelper.TABELA, null, valores);
        } finally {
            db.close();
        }
    }
    public List<Cliente> listar() {
        List<Cliente> clientes = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = null;
        try {
            cursor = db.rawQuery(
                    "SELECT " + DbHelper.NOME + ", " + DbHelper.EMAIL + ", " + DbHelper.NUMERO
                            + " FROM " + DbHelper.TABELA
                            + " ORDER BY " + DbHelper.NOME, null);

            while (cursor.moveToNext()) {
                String nome = cursor.getString(0);
                String email = cursor.getString(1);
                String numero = cursor.getString(2);
                clientes.add(new Cliente(nome, email, numero));
            }
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return clientes;
    }
}