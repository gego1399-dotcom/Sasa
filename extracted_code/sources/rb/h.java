package rb;

import O4.C0650q;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import sb.C4797a;
import sb.InterfaceC4798b;
import ub.AbstractC4917a;
import wj.InterfaceC5121a;

/* loaded from: classes.dex */
public final class h implements d, sb.c, c {

    /* renamed from: f, reason: collision with root package name */
    public static final gb.c f54597f = new gb.c("proto");

    /* renamed from: a, reason: collision with root package name */
    public final j f54598a;

    /* renamed from: b, reason: collision with root package name */
    public final tb.a f54599b;

    /* renamed from: c, reason: collision with root package name */
    public final tb.a f54600c;

    /* renamed from: d, reason: collision with root package name */
    public final a f54601d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC5121a f54602e;

    public h(tb.a aVar, tb.a aVar2, a aVar3, j jVar, InterfaceC5121a interfaceC5121a) {
        this.f54598a = jVar;
        this.f54599b = aVar;
        this.f54600c = aVar2;
        this.f54601d = aVar3;
        this.f54602e = interfaceC5121a;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, jb.i iVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(iVar.f49997a, String.valueOf(AbstractC4917a.a(iVar.f49999c))));
        byte[] bArr = iVar.f49998b;
        if (bArr != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb2.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            Cursor cursor = query;
            return !cursor.moveToNext() ? null : Long.valueOf(cursor.getLong(0));
        } finally {
            query.close();
        }
    }

    public static String g(Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(((b) it.next()).f54590a);
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static Object h(Cursor cursor, f fVar) {
        try {
            return fVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        j jVar = this.f54598a;
        Objects.requireNonNull(jVar);
        tb.a aVar = this.f54600c;
        long a2 = aVar.a();
        while (true) {
            try {
                return jVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e10) {
                if (aVar.a() >= this.f54601d.f54587c + a2) {
                    throw new C4797a("Timed out while trying to open db.", e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object c(f fVar) {
        SQLiteDatabase a2 = a();
        a2.beginTransaction();
        try {
            Object apply = fVar.apply(a2);
            a2.setTransactionSuccessful();
            return apply;
        } finally {
            a2.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f54598a.close();
    }

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, jb.i iVar, int i10) {
        ArrayList arrayList = new ArrayList();
        Long b7 = b(sQLiteDatabase, iVar);
        if (b7 == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", RRWebOptionsEvent.JsonKeys.PAYLOAD, "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b7.toString()}, null, null, null, String.valueOf(i10)), new C0650q(this, arrayList, iVar, 10));
        return arrayList;
    }

    public final void e(long j10, mb.c cVar, String str) {
        c(new qb.f(j10, str, cVar));
    }

    public final Object f(InterfaceC4798b interfaceC4798b) {
        SQLiteDatabase a2 = a();
        tb.a aVar = this.f54600c;
        long a10 = aVar.a();
        while (true) {
            try {
                a2.beginTransaction();
                try {
                    Object A9 = interfaceC4798b.A();
                    a2.setTransactionSuccessful();
                    return A9;
                } finally {
                    a2.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e10) {
                if (aVar.a() >= this.f54601d.f54587c + a10) {
                    throw new C4797a("Timed out while trying to acquire the lock.", e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
