package G2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f5496c = {"name", "length", "last_touch_timestamp"};

    /* renamed from: a, reason: collision with root package name */
    public final Object f5497a;

    /* renamed from: b, reason: collision with root package name */
    public Serializable f5498b;

    public h() {
        this.f5497a = new HashMap();
        this.f5498b = new ArrayList();
    }

    public void a(Object obj, String str) {
        HashMap hashMap = (HashMap) this.f5497a;
        obj.getClass();
        hashMap.put(str, obj);
        ((ArrayList) this.f5498b).remove(str);
    }

    public HashMap b() {
        try {
            ((String) this.f5498b).getClass();
            Cursor query = ((E2.b) this.f5497a).getReadableDatabase().query((String) this.f5498b, f5496c, null, null, null, null, null);
            try {
                HashMap hashMap = new HashMap(query.getCount());
                while (query.moveToNext()) {
                    String string = query.getString(0);
                    string.getClass();
                    hashMap.put(string, new g(query.getLong(1), query.getLong(2)));
                }
                query.close();
                return hashMap;
            } finally {
            }
        } catch (SQLException e10) {
            throw new E2.a(e10);
        }
    }

    public void c(long j10) {
        E2.b bVar = (E2.b) this.f5497a;
        try {
            String hexString = Long.toHexString(j10);
            this.f5498b = "ExoPlayerCacheFileMetadata" + hexString;
            if (E2.d.a(bVar.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    E2.d.b(writableDatabase, 2, hexString, 1);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + ((String) this.f5498b));
                    writableDatabase.execSQL("CREATE TABLE " + ((String) this.f5498b) + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e10) {
            throw new E2.a(e10);
        }
    }

    public void d(Set set) {
        ((String) this.f5498b).getClass();
        try {
            SQLiteDatabase writableDatabase = ((E2.b) this.f5497a).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete((String) this.f5498b, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th2) {
                writableDatabase.endTransaction();
                throw th2;
            }
        } catch (SQLException e10) {
            throw new E2.a(e10);
        }
    }

    public void e(String str, long j10, long j11) {
        ((String) this.f5498b).getClass();
        try {
            SQLiteDatabase writableDatabase = ((E2.b) this.f5497a).getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j10));
            contentValues.put("last_touch_timestamp", Long.valueOf(j11));
            writableDatabase.replaceOrThrow((String) this.f5498b, null, contentValues);
        } catch (SQLException e10) {
            throw new E2.a(e10);
        }
    }

    public h(E2.b bVar) {
        this.f5497a = bVar;
    }
}
