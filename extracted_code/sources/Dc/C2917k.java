package dc;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.HttpUtils;
import java.io.Closeable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: dc.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2917k extends AbstractC2903d implements Closeable {

    /* renamed from: c, reason: collision with root package name */
    public final C2919l f42139c;

    /* renamed from: d, reason: collision with root package name */
    public final F.S0 f42140d;

    /* renamed from: e, reason: collision with root package name */
    public final F.S0 f42141e;

    public C2917k(C2907f c2907f) {
        super(c2907f);
        this.f42140d = new F.S0((Clock) ((C2907f) this.f1059a).f42078c);
        this.f42141e = new F.S0((Clock) ((C2907f) this.f1059a).f42078c);
        this.f42139c = new C2919l(this, (Context) c2907f.f42076a);
    }

    @Override // dc.AbstractC2903d
    public final void c3() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f42139c.close();
        } catch (SQLiteException e10) {
            X2(e10, "Sql error closing database");
        } catch (IllegalStateException e11) {
            X2(e11, "Error closing database");
        }
    }

    public final SQLiteDatabase e3() {
        try {
            return this.f42139c.getWritableDatabase();
        } catch (SQLiteException e10) {
            W2("Error opening database", e10);
            throw e10;
        }
    }

    public final void f0() {
        d3();
        e3().setTransactionSuccessful();
    }

    public final long f3(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        d3();
        wb.i.b();
        return g3("SELECT hits_count FROM properties WHERE app_uid=? AND cid=? AND tid=?", new String[]{String.valueOf(0L), str, str2});
    }

    public final long g3(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                cursor = e3().rawQuery(str, strArr);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return 0L;
                }
                long j10 = cursor.getLong(0);
                cursor.close();
                return j10;
            } catch (SQLiteException e10) {
                M2(6, "Database error", str, e10, null);
                throw e10;
            }
        } finally {
        }
    }

    public final void h3(List list) {
        Preconditions.checkNotNull(list);
        wb.i.b();
        d3();
        if (!list.isEmpty()) {
            StringBuilder sb2 = new StringBuilder("hit_id in (");
            for (int i10 = 0; i10 < list.size(); i10++) {
                Long l10 = (Long) list.get(i10);
                if (l10 == null || l10.longValue() == 0) {
                    throw new SQLiteException("Invalid hit id");
                }
                if (i10 > 0) {
                    sb2.append(",");
                }
                sb2.append(l10);
            }
            sb2.append(")");
            String sb3 = sb2.toString();
            try {
                SQLiteDatabase e32 = e3();
                N2(Integer.valueOf(list.size()), "Deleting dispatched hits. count");
                int delete = e32.delete("hits2", sb3, null);
                if (delete != list.size()) {
                    try {
                        M2(5, "Deleted fewer hits then expected", Integer.valueOf(list.size()), Integer.valueOf(delete), sb3);
                    } catch (SQLiteException e10) {
                        e = e10;
                        SQLiteException sQLiteException = e;
                        X2(sQLiteException, "Error deleting hits");
                        throw sQLiteException;
                    }
                }
            } catch (SQLiteException e11) {
                e = e11;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014a A[Catch: SQLiteException -> 0x0150, TryCatch #2 {SQLiteException -> 0x0150, blocks: (B:66:0x013e, B:68:0x014a, B:70:0x0152), top: B:65:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0152 A[Catch: SQLiteException -> 0x0150, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x0150, blocks: (B:66:0x013e, B:68:0x014a, B:70:0x0152), top: B:65:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i3(dc.C2938v r18) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2917k.i3(dc.v):void");
    }

    public final ArrayList j3(long j10) {
        Cursor query;
        Map map;
        boolean z5;
        Preconditions.checkArgument(j10 >= 0);
        wb.i.b();
        d3();
        Cursor cursor = null;
        try {
            try {
                query = e3().query("hits2", new String[]{"hit_id", "hit_time", "hit_string", "hit_url", "hit_app_id"}, null, null, null, null, "hit_id ASC", Long.toString(j10));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SQLiteException e10) {
            e = e10;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (query.moveToFirst()) {
                do {
                    long j11 = query.getLong(0);
                    long j12 = query.getLong(1);
                    String string = query.getString(2);
                    String string2 = query.getString(3);
                    int i10 = query.getInt(4);
                    Map n3 = n3(string);
                    if (!TextUtils.isEmpty(string2) && string2.startsWith("http:")) {
                        map = n3;
                        z5 = false;
                        arrayList.add(new C2938v(this, map, j12, z5, j11, i10, null));
                    }
                    map = n3;
                    z5 = true;
                    arrayList.add(new C2938v(this, map, j12, z5, j11, i10, null));
                } while (query.moveToNext());
            }
            query.close();
            return arrayList;
        } catch (SQLiteException e11) {
            e = e11;
            X2(e, "Error loading hits from the database");
            throw e;
        } catch (Throwable th3) {
            th = th3;
            cursor = query;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long k3() {
        /*
            r8 = this;
            wb.i.b()
            r8.d3()
            java.lang.String r4 = "SELECT COUNT(*) FROM hits2"
            android.database.sqlite.SQLiteDatabase r0 = r8.e3()
            r1 = 0
            android.database.Cursor r1 = r0.rawQuery(r4, r1)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L22
            boolean r0 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L22
            if (r0 == 0) goto L26
            r0 = 0
            long r2 = r1.getLong(r0)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L22
            r1.close()
            return r2
        L20:
            r0 = move-exception
            goto L39
        L22:
            r0 = move-exception
            r5 = r0
            r7 = r1
            goto L2e
        L26:
            android.database.sqlite.SQLiteException r0 = new android.database.sqlite.SQLiteException     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L22
            java.lang.String r2 = "Database returned empty set"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L22
            throw r0     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L22
        L2e:
            java.lang.String r3 = "Database error"
            r2 = 6
            r6 = 0
            r1 = r8
            r1.M2(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L37
            throw r5     // Catch: java.lang.Throwable -> L37
        L37:
            r0 = move-exception
            r1 = r7
        L39:
            if (r1 == 0) goto L3e
            r1.close()
        L3e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2917k.k3():long");
    }

    public final void l3() {
        wb.i.b();
        d3();
        F.S0 s02 = this.f42140d;
        if (s02.R(86400000L)) {
            s02.Q();
            Y2("Deleting stale hits (if any)");
            N2(Integer.valueOf(e3().delete("hits2", "hit_time < ?", new String[]{Long.toString(((Clock) ((C2907f) this.f1059a).f42078c).currentTimeMillis() - 2592000000L)})), "Deleted stale hits, count");
        }
    }

    public final void m3(long j10) {
        wb.i.b();
        d3();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j10));
        N2(Long.valueOf(j10), "Deleting hit, id");
        h3(arrayList);
    }

    public final Map n3(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap(0);
        }
        try {
            if (!str.startsWith("?")) {
                str = str.length() != 0 ? "?".concat(str) : new String("?");
            }
            return HttpUtils.parse(new URI(str), Constants.ENCODING);
        } catch (URISyntaxException e10) {
            X2(e10, "Error parsing hit parameters");
            return new HashMap(0);
        }
    }

    public final void r0() {
        d3();
        e3().endTransaction();
    }
}
