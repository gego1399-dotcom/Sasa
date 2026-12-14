package nh;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements SQLiteDatabase.CursorFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53043a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53044b;

    public /* synthetic */ c(int i10, Object obj) {
        this.f53043a = i10;
        this.f53044b = obj;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        switch (this.f53043a) {
            case 0:
                List list = ((q) this.f53044b).f53111b;
                if (list != null) {
                    int size = list.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object b7 = q.b(list.get(i10));
                        int i11 = i10 + 1;
                        if (b7 == null) {
                            sQLiteQuery.bindNull(i11);
                        } else if (b7 instanceof byte[]) {
                            sQLiteQuery.bindBlob(i11, (byte[]) b7);
                        } else if (b7 instanceof Double) {
                            sQLiteQuery.bindDouble(i11, ((Double) b7).doubleValue());
                        } else if (b7 instanceof Integer) {
                            sQLiteQuery.bindLong(i11, ((Integer) b7).intValue());
                        } else if (b7 instanceof Long) {
                            sQLiteQuery.bindLong(i11, ((Long) b7).longValue());
                        } else if (b7 instanceof String) {
                            sQLiteQuery.bindString(i11, (String) b7);
                        } else {
                            if (!(b7 instanceof Boolean)) {
                                throw new IllegalArgumentException("Could not bind " + b7 + " from index " + i10 + ": Supported types are null, byte[], double, long, boolean and String");
                            }
                            sQLiteQuery.bindLong(i11, ((Boolean) b7).booleanValue() ? 1L : 0L);
                        }
                        i10 = i11;
                    }
                }
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            default:
                return (Cursor) ((eh.h) this.f53044b).invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
        }
    }
}
