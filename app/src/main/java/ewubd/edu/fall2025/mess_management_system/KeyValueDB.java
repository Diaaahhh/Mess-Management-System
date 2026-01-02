package ewubd.edu.fall2025.mess_management_system;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class KeyValueDB extends SQLiteOpenHelper {

    // DATABASE INFORMATION
    static final String DB_NAME = "MESS_MANAGEMENT.DB";
    public final String TABLE_KEY_VALUE = "key_value_pairs";
    public final String KEY = "keyname";
    public final String VALUE = "itemvalue";

    public KeyValueDB(Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        System.out.println("DB@OnCreate");
        createKeyValueTable(db);
    }

    private void createKeyValueTable(SQLiteDatabase db) {
        try {
            db.execSQL("CREATE TABLE key_value_pairs (keyname TEXT PRIMARY KEY, itemvalue TEXT)");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // SQL statements to change the database schema if needed
    }

    private void handleError(SQLiteDatabase db, Exception e) {
        String errorMsg = e.getMessage();
        if (errorMsg != null && errorMsg.contains("no such table")) {
            if (errorMsg.contains(TABLE_KEY_VALUE)) {
                createKeyValueTable(db);
            }
        }
    }

    public Cursor execute(String query) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = null;
        try {
            res = db.rawQuery(query, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;
    }

    public Boolean insertKeyValue(String key, String value) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(KEY, key);
        cv.put(VALUE, value);
        try {
            long result = db.insert(TABLE_KEY_VALUE, null, cv);
            return result != -1;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateValueByKey(String key, String value) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(KEY, key);
        cv.put(VALUE, value);
        try {
            int rowsAffected = db.update(TABLE_KEY_VALUE, cv, KEY + "=?", new String[]{key});
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public Integer deleteDataByKey(String key) {
        SQLiteDatabase db = this.getWritableDatabase();
        int isDeleted = 0;
        try {
            isDeleted = db.delete(TABLE_KEY_VALUE, KEY + " = ?", new String[]{key});
        } catch (Exception e) {
            handleError(db, e);
            try {
                isDeleted = db.delete(TABLE_KEY_VALUE, KEY + " = ?", new String[]{key});
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return isDeleted;
    }

    public String getValueByKey(String key) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res;
        try {
            res = db.rawQuery("SELECT * FROM " + TABLE_KEY_VALUE + " WHERE " + KEY + "='" + key + "'", null);
        } catch (Exception e) {
            handleError(db, e);
            res = db.rawQuery("SELECT * FROM " + TABLE_KEY_VALUE + " WHERE " + KEY + "='" + key + "'", null);
        }
        if (res != null && res.getCount() > 0) {
            res.moveToNext();
            String value = res.getString(1);
            res.close();
            return value;
        }
        if (res != null) {
            res.close();
        }
        return null;
    }

    public void deleteQuery(String query) {
        SQLiteDatabase db = this.getWritableDatabase();
        try {
            db.execSQL(query);
        } catch (Exception e) {
            handleError(db, e);
            try {
                db.execSQL(query);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
