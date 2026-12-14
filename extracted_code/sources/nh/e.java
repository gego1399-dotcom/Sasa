package nh;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class e {
    public static Boolean n;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f53045a;

    /* renamed from: b, reason: collision with root package name */
    public final String f53046b;

    /* renamed from: c, reason: collision with root package name */
    public final int f53047c;

    /* renamed from: d, reason: collision with root package name */
    public final int f53048d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f53049e;

    /* renamed from: h, reason: collision with root package name */
    public h f53052h;

    /* renamed from: i, reason: collision with root package name */
    public SQLiteDatabase f53053i;

    /* renamed from: l, reason: collision with root package name */
    public Integer f53056l;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f53050f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f53051g = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public int f53054j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f53055k = 0;
    public int m = 0;

    public e(Context context, String str, int i10, boolean z5, int i11) {
        this.f53049e = context;
        this.f53046b = str;
        this.f53045a = z5;
        this.f53047c = i10;
        this.f53048d = i11;
    }

    public static void a(SQLiteStatement sQLiteStatement, Object[] objArr) {
        int i10 = 0;
        while (i10 < objArr.length) {
            Object obj = objArr[i10];
            i10++;
            if (obj == null) {
                sQLiteStatement.bindNull(i10);
            } else if (obj instanceof byte[]) {
                sQLiteStatement.bindBlob(i10, (byte[]) obj);
            } else if ((obj instanceof Double) || (obj instanceof Float)) {
                sQLiteStatement.bindDouble(i10, ((Number) obj).doubleValue());
            } else if (obj instanceof Number) {
                sQLiteStatement.bindLong(i10, ((Number) obj).longValue());
            } else if (obj instanceof Boolean) {
                sQLiteStatement.bindLong(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
            } else {
                sQLiteStatement.bindString(i10, obj.toString());
            }
        }
    }

    public static HashMap c(Cursor cursor, Integer num) {
        HashMap hashMap = null;
        ArrayList arrayList = null;
        int i10 = 0;
        while (cursor.moveToNext()) {
            if (hashMap == null) {
                arrayList = new ArrayList();
                hashMap = new HashMap();
                i10 = cursor.getColumnCount();
                hashMap.put("columns", Arrays.asList(cursor.getColumnNames()));
                hashMap.put("rows", arrayList);
            }
            ArrayList arrayList2 = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                int type = cursor.getType(i11);
                arrayList2.add(type != 1 ? type != 2 ? type != 3 ? type != 4 ? null : cursor.getBlob(i11) : cursor.getString(i11) : Double.valueOf(cursor.getDouble(i11)) : Long.valueOf(cursor.getLong(i11)));
            }
            arrayList.add(arrayList2);
            if (num != null && arrayList.size() >= num.intValue()) {
                break;
            }
        }
        return hashMap == null ? new HashMap() : hashMap;
    }

    public final void b(j jVar) {
        try {
            int i10 = jVar.f53072a;
            if (AbstractC4432a.a(this.f53048d)) {
                h();
            }
            this.f53051g.remove(Integer.valueOf(i10));
            jVar.f53074c.close();
        } catch (Exception unused) {
        }
    }

    public final boolean d(za.f fVar) {
        q c0 = fVar.c0();
        if (this.f53048d >= 1) {
            h();
            c0.toString();
        }
        try {
            SQLiteStatement compileStatement = this.f53053i.compileStatement(c0.f53110a);
            a(compileStatement, c0.a());
            long executeInsert = compileStatement.executeInsert();
            if (fVar.Y()) {
                fVar.success(null);
                return true;
            }
            fVar.success(Long.valueOf(executeInsert));
            return true;
        } catch (Exception e10) {
            i(e10, fVar);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, nh.q] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v0, types: [za.f] */
    public final boolean e(za.f fVar) {
        Integer num = (Integer) fVar.V("cursorPageSize");
        ?? c0 = fVar.c0();
        if (this.f53048d >= 1) {
            h();
            c0.toString();
        }
        j jVar = null;
        try {
            try {
                c0 = this.f53053i.rawQueryWithFactory(new c(0, c0), c0.f53110a, AbstractC4432a.f53039a, null);
                try {
                    HashMap c2 = c(c0, num);
                    if (num != null && !c0.isLast() && !c0.isAfterLast()) {
                        int i10 = this.m + 1;
                        this.m = i10;
                        c2.put("cursorId", Integer.valueOf(i10));
                        j jVar2 = new j(i10, num.intValue(), c0);
                        try {
                            this.f53051g.put(Integer.valueOf(i10), jVar2);
                            jVar = jVar2;
                        } catch (Exception e10) {
                            e = e10;
                            jVar = jVar2;
                            i(e, fVar);
                            if (jVar != null) {
                                b(jVar);
                            }
                            if (jVar != null || c0 == 0) {
                                return false;
                            }
                            c0.close();
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            jVar = jVar2;
                            if (jVar == null && c0 != 0) {
                                c0.close();
                            }
                            throw th;
                        }
                    }
                    fVar.success(c2);
                    if (jVar == null) {
                        c0.close();
                    }
                    return true;
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e12) {
            e = e12;
            c0 = 0;
        } catch (Throwable th4) {
            th = th4;
            c0 = 0;
        }
    }

    public final boolean f(za.f fVar) {
        q c0 = fVar.c0();
        if (this.f53048d >= 1) {
            h();
            c0.toString();
        }
        try {
            SQLiteStatement compileStatement = this.f53053i.compileStatement(c0.f53110a);
            a(compileStatement, c0.a());
            int executeUpdateDelete = compileStatement.executeUpdateDelete();
            if (fVar.Y()) {
                fVar.success(null);
                return true;
            }
            fVar.success(Integer.valueOf(executeUpdateDelete));
            return true;
        } catch (Exception e10) {
            i(e10, fVar);
            return false;
        }
    }

    public final boolean g(za.f fVar) {
        q c0 = fVar.c0();
        if (this.f53048d >= 1) {
            h();
            c0.toString();
        }
        Object V10 = fVar.V("inTransaction");
        Boolean bool = V10 instanceof Boolean ? (Boolean) V10 : null;
        try {
            this.f53053i.execSQL(c0.f53110a, c0.a());
            synchronized (this) {
                try {
                    if (Boolean.TRUE.equals(bool)) {
                        this.f53054j++;
                    } else if (Boolean.FALSE.equals(bool)) {
                        this.f53054j--;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        } catch (Exception e10) {
            i(e10, fVar);
            return false;
        }
    }

    public final void h() {
        Thread currentThread = Thread.currentThread();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f53047c);
        sb2.append(",");
        sb2.append(currentThread.getName());
        sb2.append("(");
        sb2.append(r.a(currentThread));
        sb2.append(")");
    }

    public final void i(Exception exc, za.f fVar) {
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            fVar.b(null, "open_failed " + this.f53046b);
        } else if (exc instanceof SQLException) {
            fVar.b(android.support.v4.media.session.a.x(fVar), exc.getMessage());
        } else {
            fVar.b(android.support.v4.media.session.a.x(fVar), exc.getMessage());
        }
    }

    public final synchronized boolean j() {
        return this.f53054j > 0;
    }

    public final void k() {
        if (n == null) {
            Context context = this.f53049e;
            boolean z5 = false;
            try {
                String packageName = context.getPackageName();
                if ((Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(128L)) : context.getPackageManager().getApplicationInfo(packageName, 128)).metaData.getBoolean("com.tekartik.sqflite.wal_enabled", false)) {
                    z5 = true;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            n = Boolean.valueOf(z5);
            if (z5 && AbstractC4432a.a(this.f53048d)) {
                h();
            }
        }
        this.f53053i = SQLiteDatabase.openDatabase(this.f53046b, null, n.booleanValue() ? 805306368 : 268435456);
    }

    public final void l(oh.c cVar, Runnable runnable) {
        Integer num = (Integer) cVar.V("transactionId");
        Integer num2 = this.f53056l;
        if (num2 == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f53050f;
        if (num == null || !(num.equals(num2) || num.intValue() == -1)) {
            arrayList.add(new oh.e(runnable));
            return;
        }
        runnable.run();
        if (this.f53056l != null || arrayList.isEmpty()) {
            return;
        }
        this.f53052h.a(this, new A2.a(20, this));
    }
}
