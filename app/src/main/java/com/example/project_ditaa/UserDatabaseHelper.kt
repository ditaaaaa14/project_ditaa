package com.example.project_ditaa


import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class UserDatabaseHelper(context: Context): SQLiteOpenHelper(context, DATABASE_NAME,null, DATABASE_VERSION) {
    companion object {
        private const val DATABASE_NAME = "userdb"
        private const val DATABASE_VERSION = 1
        private const val TABLE_USER = "user"
        private const val COLUMN_PASSWORD = "password"
        private const val COLUMN_USERNAME = "username"
        private const val COLUMN_ID = "id"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createUserTable = """
         CREATE TABLE STABLE_USER(
         "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
         $COLUMN_USERNAME TEXT NOT NULL,
         $COLUMN_ID TEXT NOT NULL"
         )
     """.trimIndent()
        db?.execSQL(createUserTable)

        // Sample data
        val sampleInsert = """
        val sampleInsert = ""${'"'}
    INSERT INTO $TABLE_USER ($COLUMN_USERNAME, $COLUMN_PASSWORD)
    VALUES ('dita', '12345'), ('user', 'password')
""${'"'}.trimIndent()

         """
        db?.execSQL(sampleInsert)
    }

    override fun onUpgrade(db: SQLiteDatabase?,oldVersion : Int, newVersion: Int){
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_USER")
        onCreate(db)
    }

    fun checkUser(username: String, password: String): Boolean{
        val db = this.readableDatabase
        val query = "SELECT * FROM $TABLE_USER WHERE $COLUMN_USERNAME = ? AND $COLUMN_ID = ?"
        val cursar = db.rawQuery(query, arrayOf(username, password))
        val exists = cursar.count > 0
        cursar.close()
        db.close()
        return exists
    }

}
