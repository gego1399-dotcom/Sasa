package Zd;

import A.B;
import B.V0;
import Rh.C;
import Rj.J;
import W2.o;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import dc.C2914i0;
import de.C2954e;
import de.C2957h;
import fe.C3306c;
import io.sentry.protocol.User;
import j$.net.URLEncoder;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.k;
import le.j;
import le.p;
import le.r;
import org.json.JSONException;
import org.json.JSONTokener;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f19304e = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f19305a;

    /* renamed from: b, reason: collision with root package name */
    public final C2914i0 f19306b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f19307c;

    /* renamed from: d, reason: collision with root package name */
    public long f19308d = 0;

    public f(Context context, C2954e c2954e, String str) {
        try {
            String encode = URLEncoder.encode(str, "utf-8");
            this.f19306b = c2954e.b("Persistence");
            try {
                SQLiteDatabase writableDatabase = new e(context, encode, null, 2, 0).getWritableDatabase();
                writableDatabase.rawQuery("PRAGMA locking_mode = EXCLUSIVE", null).close();
                writableDatabase.beginTransaction();
                writableDatabase.endTransaction();
                this.f19305a = writableDatabase;
            } catch (SQLiteException e10) {
                if (!(e10 instanceof SQLiteDatabaseLockedException)) {
                    throw e10;
                }
                throw new Yd.d("Failed to gain exclusive lock to Firebase Database's offline persistence. This generally means you are using Firebase Database from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing FirebaseDatabase in your Application class. If you are intentionally using Firebase Database from multiple processes, you can only enable offline persistence (i.e. call setPersistenceEnabled(true)) in one of them.", e10);
            }
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static String b(Collection collection) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = collection.iterator();
        boolean z5 = true;
        while (it.hasNext()) {
            long longValue = ((Long) it.next()).longValue();
            if (!z5) {
                sb2.append(",");
            }
            sb2.append(longValue);
            z5 = false;
        }
        return sb2.toString();
    }

    public static r c(byte[] bArr) {
        Charset charset = f19304e;
        try {
            try {
                return k.f(kc.d.R(new JSONTokener(new String(bArr, charset)).nextValue()), j.f51404e);
            } catch (JSONException e10) {
                throw new IOException(e10);
            }
        } catch (IOException e11) {
            throw new RuntimeException("Could not deserialize node: ".concat(new String(bArr, charset)), e11);
        }
    }

    public static byte[] e(List list) {
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((byte[]) it.next()).length;
        }
        byte[] bArr = new byte[i10];
        Iterator it2 = list.iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            byte[] bArr2 = (byte[]) it2.next();
            System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
            i11 += bArr2.length;
        }
        return bArr;
    }

    public static String i(C2957h c2957h, int i10) {
        return k(c2957h) + String.format(Locale.US, ".part-%04d", Integer.valueOf(i10));
    }

    public static String j(String str) {
        ge.k.b("Path keys must end with a '/'", str.endsWith("/"));
        return str.substring(0, str.length() - 1) + '0';
    }

    public static String k(C2957h c2957h) {
        if (c2957h.isEmpty()) {
            return "/";
        }
        return c2957h.toString() + "/";
    }

    public static byte[] r(Object obj) {
        try {
            return kc.d.L(obj).getBytes(f19304e);
        } catch (IOException e10) {
            throw new RuntimeException("Could not serialize leaf node", e10);
        }
    }

    public static ArrayList t(byte[] bArr) {
        int length = ((bArr.length - 1) / 262144) + 1;
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 262144;
            int min = Math.min(262144, bArr.length - i11);
            byte[] bArr2 = new byte[min];
            System.arraycopy(bArr, i11, bArr2, 0, min);
            arrayList.add(bArr2);
        }
        return arrayList;
    }

    public final void a() {
        ge.k.b("runInTransaction called when an existing transaction is already in progress.", !this.f19307c);
        C2914i0 c2914i0 = this.f19306b;
        if (c2914i0.p()) {
            c2914i0.i("Starting transaction.", null, new Object[0]);
        }
        this.f19305a.beginTransaction();
        this.f19307c = true;
        this.f19308d = System.currentTimeMillis();
    }

    public final void d() {
        this.f19305a.endTransaction();
        this.f19307c = false;
        long currentTimeMillis = System.currentTimeMillis() - this.f19308d;
        C2914i0 c2914i0 = this.f19306b;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i(B.l("Transaction completed. Elapsed: ", currentTimeMillis, "ms"), null, new Object[0]);
        }
    }

    public final r f(C2957h c2957h) {
        long j10;
        r c2;
        C2957h c2957h2;
        f fVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        Cursor g8 = fVar.g(c2957h, new String[]{"path", AppMeasurementSdk.ConditionalUserProperty.VALUE});
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        long currentTimeMillis3 = System.currentTimeMillis();
        while (g8.moveToNext()) {
            try {
                arrayList.add(g8.getString(0));
                arrayList2.add(g8.getBlob(1));
            } catch (Throwable th2) {
                g8.close();
                throw th2;
            }
        }
        g8.close();
        long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis3;
        long currentTimeMillis5 = System.currentTimeMillis();
        r rVar = j.f51404e;
        HashMap hashMap = new HashMap();
        int i10 = 0;
        boolean z5 = false;
        while (true) {
            int size = arrayList2.size();
            long j11 = currentTimeMillis;
            C2914i0 c2914i0 = fVar.f19306b;
            if (i10 >= size) {
                long j12 = currentTimeMillis5;
                for (Map.Entry entry : hashMap.entrySet()) {
                    rVar = rVar.o(C2957h.z(c2957h, (C2957h) entry.getKey()), (r) entry.getValue());
                }
                long currentTimeMillis6 = System.currentTimeMillis() - j12;
                long currentTimeMillis7 = System.currentTimeMillis() - j11;
                if (c2914i0.p()) {
                    Locale locale = Locale.US;
                    StringBuilder k10 = j0.f.k(arrayList2.size(), J.A(rVar), "Loaded a total of ", " rows for a total of ", " nodes at ");
                    k10.append(c2957h);
                    k10.append(" in ");
                    k10.append(currentTimeMillis7);
                    B.y(k10, "ms (Query: ", currentTimeMillis2, "ms, Loading: ");
                    k10.append(currentTimeMillis4);
                    k10.append("ms, Serializing: ");
                    k10.append(currentTimeMillis6);
                    k10.append("ms)");
                    c2914i0.i(k10.toString(), null, new Object[0]);
                }
                return rVar;
            }
            if (((String) arrayList.get(i10)).endsWith(".part-0000")) {
                j10 = currentTimeMillis5;
                c2957h2 = new C2957h(B.i(10, 0, (String) arrayList.get(i10)));
                int i11 = i10 + 1;
                String k11 = k(c2957h2);
                if (!((String) arrayList.get(i10)).startsWith(k11)) {
                    throw new IllegalStateException("Extracting split nodes needs to start with path prefix");
                }
                while (i11 < arrayList.size() && ((String) arrayList.get(i11)).equals(i(c2957h2, i11 - i10))) {
                    i11++;
                }
                if (i11 < arrayList.size()) {
                    if (((String) arrayList.get(i11)).startsWith(k11 + ".part-")) {
                        throw new IllegalStateException("Run did not finish with all parts");
                    }
                }
                int i12 = i11 - i10;
                if (c2914i0.p()) {
                    c2914i0.i(C.j(i12, "Loading split node with ", " parts."), null, new Object[0]);
                }
                int i13 = i12 + i10;
                c2 = c(e(arrayList2.subList(i10, i13)));
                i10 = i13 - 1;
            } else {
                j10 = currentTimeMillis5;
                c2 = c((byte[]) arrayList2.get(i10));
                c2957h2 = new C2957h((String) arrayList.get(i10));
            }
            if (c2957h2.w() != null && c2957h2.w().equals(le.c.f51391d)) {
                hashMap.put(c2957h2, c2);
            } else if (c2957h2.t(c2957h)) {
                ge.k.b("Descendants of path must come after ancestors.", !z5);
                rVar = c2.p0(C2957h.z(c2957h2, c2957h));
            } else {
                if (!c2957h.t(c2957h2)) {
                    throw new IllegalStateException("Loading an unrelated row with path " + c2957h2 + " for " + c2957h);
                }
                rVar = rVar.o(C2957h.z(c2957h, c2957h2), c2);
                z5 = true;
            }
            i10++;
            fVar = this;
            currentTimeMillis = j11;
            currentTimeMillis5 = j10;
        }
    }

    public final Cursor g(C2957h c2957h, String[] strArr) {
        String k10 = k(c2957h);
        String j10 = j(k10);
        int size = c2957h.size() + 3;
        String[] strArr2 = new String[size];
        int i10 = 0;
        ge.k.c(size >= c2957h.size() + 1);
        StringBuilder sb2 = new StringBuilder("(");
        C2957h c2957h2 = c2957h;
        while (!c2957h2.isEmpty()) {
            sb2.append("path = ? OR ");
            strArr2[i10] = k(c2957h2);
            c2957h2 = c2957h2.y();
            i10++;
        }
        sb2.append("path = ?)");
        strArr2[i10] = k(C2957h.f42393d);
        String h6 = j0.f.h(sb2.toString(), " OR (path > ? AND path < ?)");
        strArr2[c2957h.size() + 1] = k10;
        strArr2[c2957h.size() + 2] = j10;
        return this.f19305a.query("serverCache", strArr, h6, strArr2, null, null, "path");
    }

    public final HashSet h(Set set) {
        C2914i0 c2914i0 = this.f19306b;
        long currentTimeMillis = System.currentTimeMillis();
        Cursor query = this.f19305a.query(true, "trackedKeys", new String[]{"key"}, "id IN (" + b(set) + ")", null, null, null, null, null);
        HashSet hashSet = new HashSet();
        while (query.moveToNext()) {
            try {
                hashSet.add(le.c.b(query.getString(0)));
            } catch (Throwable th2) {
                query.close();
                throw th2;
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i("Loaded " + hashSet.size() + " tracked queries keys for tracked queries " + set.toString() + " in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
        query.close();
        return hashSet;
    }

    public final void l(C2957h c2957h, C2957h c2957h2, ge.d dVar, ge.d dVar2, C3306c c3306c, ArrayList arrayList) {
        Object obj;
        ge.d dVar3 = c3306c.f44681a;
        if (dVar.f45321a == null) {
            for (Map.Entry entry : dVar.f45322b) {
                le.c cVar = (le.c) entry.getKey();
                ge.d t9 = dVar3.t((le.c) entry.getKey());
                if (t9.f45321a == null && (obj = dVar3.f45321a) != null) {
                    t9 = t9.z(C2957h.f42393d, (Boolean) obj);
                }
                l(c2957h, c2957h2.r(cVar), (ge.d) entry.getValue(), dVar2.t(cVar), new C3306c(t9), arrayList);
            }
            return;
        }
        C2111q c2111q = new C2111q(14, new o(7, dVar2));
        dVar3.getClass();
        C2957h c2957h3 = C2957h.f42393d;
        Integer num = (Integer) dVar3.r(c2957h3, c2111q, 0);
        if (num.intValue() > 0) {
            C2957h n = c2957h.n(c2957h2);
            C2914i0 c2914i0 = this.f19306b;
            if (c2914i0.p()) {
                Locale locale = Locale.US;
                c2914i0.i("Need to rewrite " + num + " nodes below path " + n, null, new Object[0]);
            }
            C2111q c2111q2 = new C2111q(14, new V0(dVar2, arrayList, c2957h2, f(n), 21));
            dVar3.getClass();
            dVar3.r(c2957h3, c2111q2, null);
        }
    }

    public final int m(C2957h c2957h) {
        String k10 = k(c2957h);
        return this.f19305a.delete("serverCache", "path >= ? AND path < ?", new String[]{k10, j(k10)});
    }

    public final void n(long j10) {
        v();
        long currentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.FALSE);
        contentValues.put("lastUse", Long.valueOf(j10));
        this.f19305a.updateWithOnConflict("trackedQueries", contentValues, "active = 1", new String[0], 5);
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        C2914i0 c2914i0 = this.f19306b;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i(B.l("Reset active tracked queries in ", currentTimeMillis2, "ms"), null, new Object[0]);
        }
    }

    public final int o(C2957h c2957h, r rVar) {
        long r5 = J.r(rVar);
        if (!(rVar instanceof le.f) || r5 <= 16384) {
            p(c2957h, rVar);
            return 1;
        }
        C2914i0 c2914i0 = this.f19306b;
        int i10 = 0;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i("Node estimated serialized size at path " + c2957h + " of " + r5 + " bytes exceeds limit of 16384 bytes. Splitting up.", null, new Object[0]);
        }
        Iterator it = rVar.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            i10 += o(c2957h.r(pVar.f51415a), pVar.f51416b);
        }
        if (!rVar.j0().isEmpty()) {
            p(c2957h.r(le.c.f51391d), rVar.j0());
            i10++;
        }
        p(c2957h, j.f51404e);
        return i10 + 1;
    }

    public final void p(C2957h c2957h, r rVar) {
        byte[] r5 = r(rVar.e0(true));
        int length = r5.length;
        SQLiteDatabase sQLiteDatabase = this.f19305a;
        if (length < 262144) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("path", k(c2957h));
            contentValues.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, r5);
            sQLiteDatabase.insertWithOnConflict("serverCache", null, contentValues, 5);
            return;
        }
        ArrayList t9 = t(r5);
        C2914i0 c2914i0 = this.f19306b;
        if (c2914i0.p()) {
            c2914i0.i("Saving huge leaf node with " + t9.size() + " parts.", null, new Object[0]);
        }
        for (int i10 = 0; i10 < t9.size(); i10++) {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("path", i(c2957h, i10));
            contentValues2.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, (byte[]) t9.get(i10));
            sQLiteDatabase.insertWithOnConflict("serverCache", null, contentValues2, 5);
        }
    }

    public final void q(C2957h c2957h, long j10, String str, byte[] bArr) {
        v();
        String[] strArr = {String.valueOf(j10)};
        SQLiteDatabase sQLiteDatabase = this.f19305a;
        sQLiteDatabase.delete("writes", "id = ?", strArr);
        if (bArr.length < 262144) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(User.JsonKeys.ID, Long.valueOf(j10));
            contentValues.put("path", k(c2957h));
            contentValues.put("type", str);
            contentValues.put("part", (Integer) null);
            contentValues.put("node", bArr);
            sQLiteDatabase.insertWithOnConflict("writes", null, contentValues, 5);
            return;
        }
        ArrayList t9 = t(bArr);
        for (int i10 = 0; i10 < t9.size(); i10++) {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put(User.JsonKeys.ID, Long.valueOf(j10));
            contentValues2.put("path", k(c2957h));
            contentValues2.put("type", str);
            contentValues2.put("part", Integer.valueOf(i10));
            contentValues2.put("node", (byte[]) t9.get(i10));
            sQLiteDatabase.insertWithOnConflict("writes", null, contentValues2, 5);
        }
    }

    public final long s() {
        Cursor rawQuery = this.f19305a.rawQuery("SELECT sum(length(value) + length(path)) FROM serverCache", null);
        try {
            if (rawQuery.moveToFirst()) {
                return rawQuery.getLong(0);
            }
            throw new IllegalStateException("Couldn't read database result!");
        } finally {
            rawQuery.close();
        }
    }

    public final void u(C2957h c2957h, r rVar, boolean z5) {
        int i10;
        int i11;
        long currentTimeMillis = System.currentTimeMillis();
        if (z5) {
            Iterator it = rVar.iterator();
            int i12 = 0;
            int i13 = 0;
            while (it.hasNext()) {
                p pVar = (p) it.next();
                i13 += m(c2957h.r(pVar.f51415a));
                i12 += o(c2957h.r(pVar.f51415a), pVar.f51416b);
            }
            i10 = i12;
            i11 = i13;
        } else {
            i11 = m(c2957h);
            i10 = o(c2957h, rVar);
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        C2914i0 c2914i0 = this.f19306b;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            String c2957h2 = c2957h.toString();
            StringBuilder k10 = j0.f.k(i10, i11, "Persisted a total of ", " rows and deleted ", " rows for a set at ");
            k10.append(c2957h2);
            k10.append(" in ");
            k10.append(currentTimeMillis2);
            k10.append("ms");
            c2914i0.i(k10.toString(), null, new Object[0]);
        }
    }

    public final void v() {
        ge.k.b("Transaction expected to already be in progress.", this.f19307c);
    }
}
