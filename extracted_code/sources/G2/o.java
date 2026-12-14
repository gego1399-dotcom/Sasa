package G2;

import C2.P;
import P4.y;
import Rh.C;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import io.sentry.protocol.User;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class o implements p {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f5523e = {User.JsonKeys.ID, "key", "metadata"};

    /* renamed from: a, reason: collision with root package name */
    public final E2.b f5524a;

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f5525b = new SparseArray();

    /* renamed from: c, reason: collision with root package name */
    public String f5526c;

    /* renamed from: d, reason: collision with root package name */
    public String f5527d;

    public o(E2.b bVar) {
        this.f5524a = bVar;
    }

    @Override // G2.p
    public final boolean a() {
        try {
            SQLiteDatabase readableDatabase = this.f5524a.getReadableDatabase();
            String str = this.f5526c;
            str.getClass();
            return E2.d.a(readableDatabase, 1, str) != -1;
        } catch (SQLException e10) {
            throw new E2.a(e10);
        }
    }

    @Override // G2.p
    public final void b(HashMap hashMap) {
        SparseArray sparseArray = this.f5525b;
        if (sparseArray.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.f5524a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                try {
                    n nVar = (n) sparseArray.valueAt(i10);
                    if (nVar == null) {
                        int keyAt = sparseArray.keyAt(i10);
                        String str = this.f5527d;
                        str.getClass();
                        writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(keyAt)});
                    } else {
                        h(writableDatabase, nVar);
                    }
                } catch (Throwable th2) {
                    writableDatabase.endTransaction();
                    throw th2;
                }
            }
            writableDatabase.setTransactionSuccessful();
            sparseArray.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e10) {
            throw new E2.a(e10);
        }
    }

    @Override // G2.p
    public final void c(long j10) {
        String hexString = Long.toHexString(j10);
        this.f5526c = hexString;
        this.f5527d = C.p("ExoPlayerCacheIndex", hexString);
    }

    @Override // G2.p
    public final void d(n nVar) {
        this.f5525b.put(nVar.f5518a, nVar);
    }

    @Override // G2.p
    public final void delete() {
        E2.b bVar = this.f5524a;
        String str = this.f5526c;
        str.getClass();
        try {
            String concat = "ExoPlayerCacheIndex".concat(str);
            SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                int i10 = E2.d.f3766a;
                try {
                    if (P.c0(writableDatabase, "ExoPlayerVersions")) {
                        writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + concat);
                    writableDatabase.setTransactionSuccessful();
                } catch (SQLException e10) {
                    throw new E2.a(e10);
                }
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e11) {
            throw new E2.a(e11);
        }
    }

    @Override // G2.p
    public final void e(HashMap hashMap) {
        try {
            SQLiteDatabase writableDatabase = this.f5524a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                i(writableDatabase);
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    h(writableDatabase, (n) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                this.f5525b.clear();
                writableDatabase.endTransaction();
            } catch (Throwable th2) {
                writableDatabase.endTransaction();
                throw th2;
            }
        } catch (SQLException e10) {
            throw new E2.a(e10);
        }
    }

    @Override // G2.p
    public final void f(n nVar, boolean z5) {
        int i10 = nVar.f5518a;
        SparseArray sparseArray = this.f5525b;
        if (z5) {
            sparseArray.delete(i10);
        } else {
            sparseArray.put(i10, null);
        }
    }

    @Override // G2.p
    public final void g(HashMap hashMap, SparseArray sparseArray) {
        E2.b bVar = this.f5524a;
        y.x(this.f5525b.size() == 0);
        try {
            SQLiteDatabase readableDatabase = bVar.getReadableDatabase();
            String str = this.f5526c;
            str.getClass();
            if (E2.d.a(readableDatabase, 1, str) != 1) {
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    i(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th2) {
                    writableDatabase.endTransaction();
                    throw th2;
                }
            }
            SQLiteDatabase readableDatabase2 = bVar.getReadableDatabase();
            String str2 = this.f5527d;
            str2.getClass();
            Cursor query = readableDatabase2.query(str2, f5523e, null, null, null, null, null);
            while (query.moveToNext()) {
                try {
                    int i10 = query.getInt(0);
                    String string = query.getString(1);
                    string.getClass();
                    hashMap.put(string, new n(i10, string, A8.a.i(new DataInputStream(new ByteArrayInputStream(query.getBlob(2))))));
                    sparseArray.put(i10, string);
                } finally {
                }
            }
            query.close();
        } catch (SQLiteException e10) {
            hashMap.clear();
            sparseArray.clear();
            throw new E2.a(e10);
        }
    }

    public final void h(SQLiteDatabase sQLiteDatabase, n nVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        A8.a.k(nVar.f5522e, new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put(User.JsonKeys.ID, Integer.valueOf(nVar.f5518a));
        contentValues.put("key", nVar.f5519b);
        contentValues.put("metadata", byteArray);
        String str = this.f5527d;
        str.getClass();
        sQLiteDatabase.replaceOrThrow(str, null, contentValues);
    }

    public final void i(SQLiteDatabase sQLiteDatabase) {
        String str = this.f5526c;
        str.getClass();
        E2.d.b(sQLiteDatabase, 1, str, 1);
        String str2 = this.f5527d;
        str2.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str2));
        sQLiteDatabase.execSQL("CREATE TABLE " + this.f5527d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
    }
}
