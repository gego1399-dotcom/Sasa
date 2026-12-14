package s4;

import Hh.H;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import androidx.room.C1420z;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import nc.J0;
import r4.InterfaceC4695a;
import t4.C4850a;
import u4.C4905a;

/* renamed from: s4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4778f extends SQLiteOpenHelper {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f54758h = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Context f54759a;

    /* renamed from: b, reason: collision with root package name */
    public final J0 f54760b;

    /* renamed from: c, reason: collision with root package name */
    public final H f54761c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f54762d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f54763e;

    /* renamed from: f, reason: collision with root package name */
    public final C4905a f54764f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f54765g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4778f(Context context, String str, final J0 j02, final H callback, boolean z5) {
        super(context, str, null, callback.f6531b, new DatabaseErrorHandler() { // from class: s4.c
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i10 = C4778f.f54758h;
                Intrinsics.checkNotNull(sQLiteDatabase);
                C4774b H4 = Vb.c.H(j02, sQLiteDatabase);
                H.this.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + H4 + ".path");
                SQLiteDatabase sQLiteDatabase2 = H4.f54747a;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        H.a(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> list = null;
                try {
                    try {
                        list = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Object second = ((Pair) it.next()).second;
                                Intrinsics.c(second, "second");
                                H.a((String) second);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                H.a(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    H4.close();
                } catch (IOException unused2) {
                }
                if (list != null) {
                    return;
                }
            }
        });
        String str2;
        Intrinsics.d(context, "context");
        Intrinsics.d(callback, "callback");
        this.f54759a = context;
        this.f54760b = j02;
        this.f54761c = callback;
        this.f54762d = z5;
        if (str == null) {
            str2 = UUID.randomUUID().toString();
            Intrinsics.c(str2, "toString(...)");
        } else {
            str2 = str;
        }
        this.f54764f = new C4905a(str2, context.getCacheDir(), false);
    }

    public final InterfaceC4695a a(boolean z5) {
        C4905a c4905a = this.f54764f;
        try {
            c4905a.a((this.f54765g || getDatabaseName() == null) ? false : true);
            this.f54763e = false;
            SQLiteDatabase c2 = c(z5);
            if (!this.f54763e) {
                C4774b b7 = b(c2);
                c4905a.b();
                return b7;
            }
            close();
            InterfaceC4695a a2 = a(z5);
            c4905a.b();
            return a2;
        } catch (Throwable th2) {
            c4905a.b();
            throw th2;
        }
    }

    public final C4774b b(SQLiteDatabase sqLiteDatabase) {
        Intrinsics.d(sqLiteDatabase, "sqLiteDatabase");
        return Vb.c.H(this.f54760b, sqLiteDatabase);
    }

    public final SQLiteDatabase c(boolean z5) {
        SQLiteDatabase readableDatabase;
        SQLiteDatabase readableDatabase2;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z6 = this.f54765g;
        Context context = this.f54759a;
        if (databaseName != null && !z6 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z5) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                Intrinsics.checkNotNull(writableDatabase);
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase3 = getReadableDatabase();
            Intrinsics.checkNotNull(readableDatabase3);
            return readableDatabase3;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z5) {
                    readableDatabase2 = getWritableDatabase();
                    Intrinsics.checkNotNull(readableDatabase2);
                } else {
                    readableDatabase2 = getReadableDatabase();
                    Intrinsics.checkNotNull(readableDatabase2);
                }
                return readableDatabase2;
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof C4776d) {
                    C4776d c4776d = (C4776d) th;
                    int ordinal = c4776d.f54750a.ordinal();
                    th = c4776d.f54751b;
                    if (ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 3) {
                        throw th;
                    }
                    if (ordinal != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                if (!(th instanceof SQLiteException) || databaseName == null || !this.f54762d) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    if (z5) {
                        readableDatabase = getWritableDatabase();
                        Intrinsics.checkNotNull(readableDatabase);
                    } else {
                        readableDatabase = getReadableDatabase();
                        Intrinsics.checkNotNull(readableDatabase);
                    }
                    return readableDatabase;
                } catch (C4776d e10) {
                    throw e10.f54751b;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        C4905a c4905a = this.f54764f;
        try {
            c4905a.a(c4905a.f55384a);
            super.close();
            this.f54760b.f52359b = null;
            this.f54765g = false;
        } finally {
            c4905a.b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase db2) {
        Intrinsics.d(db2, "db");
        boolean z5 = this.f54763e;
        H h6 = this.f54761c;
        if (!z5 && h6.f6531b != db2.getVersion()) {
            db2.setMaxSqlCacheSize(1);
        }
        try {
            b(db2);
            h6.getClass();
        } catch (Throwable th2) {
            throw new C4776d(EnumC4777e.f54752a, th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sqLiteDatabase) {
        Intrinsics.d(sqLiteDatabase, "sqLiteDatabase");
        try {
            ((C1420z) this.f54761c.f6532c).c(new C4850a(b(sqLiteDatabase)));
        } catch (Throwable th2) {
            throw new C4776d(EnumC4777e.f54753b, th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase db2, int i10, int i11) {
        Intrinsics.d(db2, "db");
        this.f54763e = true;
        try {
            this.f54761c.c(b(db2), i10, i11);
        } catch (Throwable th2) {
            throw new C4776d(EnumC4777e.f54755d, th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase db2) {
        Intrinsics.d(db2, "db");
        if (!this.f54763e) {
            try {
                H h6 = this.f54761c;
                C4774b b7 = b(db2);
                C1420z c1420z = (C1420z) h6.f6532c;
                c1420z.e(new C4850a(b7));
                c1420z.f22527h = b7;
            } catch (Throwable th2) {
                throw new C4776d(EnumC4777e.f54756e, th2);
            }
        }
        this.f54765g = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sqLiteDatabase, int i10, int i11) {
        Intrinsics.d(sqLiteDatabase, "sqLiteDatabase");
        this.f54763e = true;
        try {
            this.f54761c.c(b(sqLiteDatabase), i10, i11);
        } catch (Throwable th2) {
            throw new C4776d(EnumC4777e.f54754c, th2);
        }
    }
}
