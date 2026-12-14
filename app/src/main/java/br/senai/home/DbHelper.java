package br.senai.home;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {

    public static final String NOME_BANCO = "clientes.db";
    public static final int VERSAO = 2;

    public static final String TABELA = "cliente";
    public static final String id_cliente = "id";
    public static final String NOME = "nome";
    public static final String EMAIL = "email";
    public static final String NUMERO = "numero";

    public DbHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABELA + " ("
                + id_cliente + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + NOME + " TEXT NOT NULL, "
                + EMAIL + " TEXT, "
                + NUMERO + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABELA);
        onCreate(db);
    }
}
