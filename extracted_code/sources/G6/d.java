package G6;

import A.B;
import A.s0;
import G0.C0398g;
import Rh.C;
import Y.i;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.google.android.gms.internal.identity.C2111q;
import dc.C2914i0;
import de.C2951b;
import de.C2957h;
import de.C2960k;
import de.I;
import fe.C3304a;
import fe.C3306c;
import fe.InterfaceC3305b;
import ge.k;
import io.sentry.protocol.User;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import le.j;
import le.l;
import le.r;
import nc.E1;
import org.json.JSONException;
import org.json.JSONTokener;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class d implements a, InterfaceC3305b {

    /* renamed from: a, reason: collision with root package name */
    public long f5560a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5561b;

    /* renamed from: c, reason: collision with root package name */
    public Object f5562c;

    /* renamed from: d, reason: collision with root package name */
    public Object f5563d;

    /* renamed from: e, reason: collision with root package name */
    public Object f5564e;

    public /* synthetic */ d(E1 e12) {
        this.f5564e = e12;
    }

    @Override // G6.a
    public File a(C6.f fVar) {
        String O02 = ((i) this.f5561b).O0(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(fVar);
        }
        try {
            s0 f6 = t().f(O02);
            if (f6 != null) {
                return ((File[]) f6.f200b)[0];
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }

    @Override // fe.InterfaceC3305b
    public void b(long j10, C2957h c2957h, r rVar) {
        Zd.f fVar = (Zd.f) this.f5561b;
        fVar.v();
        long currentTimeMillis = System.currentTimeMillis();
        fVar.q(c2957h, j10, "o", Zd.f.r(rVar.e0(true)));
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        C2914i0 c2914i0 = fVar.f19306b;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i(B.l("Persisted user overwrite in ", currentTimeMillis2, "ms"), null, new Object[0]);
        }
    }

    @Override // fe.InterfaceC3305b
    public Object c(Callable callable) {
        Zd.f fVar = (Zd.f) this.f5561b;
        fVar.a();
        try {
            Object call = callable.call();
            fVar.f19305a.setTransactionSuccessful();
            return call;
        } finally {
        }
    }

    @Override // fe.InterfaceC3305b
    public void d(C2957h c2957h, C2951b c2951b) {
        Iterator it = c2951b.f42370a.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j(c2957h.n((C2957h) entry.getKey()), (r) entry.getValue());
        }
    }

    @Override // fe.InterfaceC3305b
    public void e(ie.g gVar, HashSet hashSet, HashSet hashSet2) {
        k.b("We should only track keys for filtered queries.", !gVar.f47158b.h());
        fe.d b7 = ((fe.e) this.f5562c).b(gVar);
        k.b("We only expect tracked keys for currently-active queries.", b7 != null && b7.f44686e);
        Zd.f fVar = (Zd.f) this.f5561b;
        long j10 = b7.f44682a;
        C2914i0 c2914i0 = fVar.f19306b;
        SQLiteDatabase sQLiteDatabase = fVar.f19305a;
        fVar.v();
        long currentTimeMillis = System.currentTimeMillis();
        String valueOf = String.valueOf(j10);
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.delete("trackedKeys", "id = ? AND key = ?", new String[]{valueOf, ((le.c) it.next()).f51393a});
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            le.c cVar = (le.c) it2.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put(User.JsonKeys.ID, Long.valueOf(j10));
            contentValues.put("key", cVar.f51393a);
            sQLiteDatabase.insertWithOnConflict("trackedKeys", null, contentValues, 5);
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            StringBuilder k10 = j0.f.k(hashSet.size(), hashSet2.size(), "Updated tracked query keys (", " added, ", " removed) for tracked query id ");
            k10.append(j10);
            k10.append(" in ");
            k10.append(currentTimeMillis2);
            k10.append("ms");
            c2914i0.i(k10.toString(), null, new Object[0]);
        }
    }

    @Override // fe.InterfaceC3305b
    public List f() {
        byte[] e10;
        I i10;
        Zd.f fVar = (Zd.f) this.f5561b;
        C2914i0 c2914i0 = fVar.f19306b;
        String[] strArr = {User.JsonKeys.ID, "path", "type", "part", "node"};
        long currentTimeMillis = System.currentTimeMillis();
        Cursor query = fVar.f19305a.query("writes", strArr, null, null, null, null, "id, part");
        ArrayList arrayList = new ArrayList();
        while (query.moveToNext()) {
            try {
                try {
                    long j10 = query.getLong(0);
                    C2957h c2957h = new C2957h(query.getString(1));
                    String string = query.getString(2);
                    if (query.isNull(3)) {
                        e10 = query.getBlob(4);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        do {
                            arrayList2.add(query.getBlob(4));
                            if (!query.moveToNext()) {
                                break;
                            }
                        } while (query.getLong(0) == j10);
                        query.moveToPrevious();
                        e10 = Zd.f.e(arrayList2);
                    }
                    try {
                        Object R5 = kc.d.R(new JSONTokener(new String(e10, Zd.f.f19304e)).nextValue());
                        if ("o".equals(string)) {
                            i10 = new I(j10, c2957h, kotlin.jvm.internal.k.f(R5, j.f51404e));
                        } else {
                            if (!"m".equals(string)) {
                                throw new IllegalStateException("Got invalid write type: " + string);
                            }
                            i10 = new I(j10, C2951b.x((Map) R5), c2957h);
                        }
                        arrayList.add(i10);
                    } catch (JSONException e11) {
                        throw new IOException(e11);
                    }
                } catch (IOException e12) {
                    throw new RuntimeException("Failed to load writes", e12);
                }
            } catch (Throwable th2) {
                query.close();
                throw th2;
            }
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i("Loaded " + arrayList.size() + " writes in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
        query.close();
        return arrayList;
    }

    @Override // G6.a
    public void g(C6.f fVar, C5066c c5066c) {
        b bVar;
        boolean z5;
        String O02 = ((i) this.f5561b).O0(fVar);
        io.sentry.internal.debugmeta.b bVar2 = (io.sentry.internal.debugmeta.b) this.f5563d;
        synchronized (bVar2) {
            bVar = (b) ((HashMap) bVar2.f49152b).get(O02);
            if (bVar == null) {
                c cVar = (c) bVar2.f49153c;
                synchronized (cVar.f5559a) {
                    bVar = (b) cVar.f5559a.poll();
                }
                if (bVar == null) {
                    bVar = new b();
                }
                ((HashMap) bVar2.f49152b).put(O02, bVar);
            }
            bVar.f5558b++;
        }
        bVar.f5557a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(fVar);
            }
            try {
                A6.e t9 = t();
                if (t9.f(O02) == null) {
                    A6.c d7 = t9.d(O02);
                    if (d7 == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(O02));
                    }
                    try {
                        if (((C6.b) c5066c.f56856b).f(c5066c.f56857c, d7.t(), (C6.i) c5066c.f56858d)) {
                            A6.e.a((A6.e) d7.f657d, d7, true);
                            d7.f654a = true;
                        }
                        if (!z5) {
                            try {
                                d7.a();
                            } catch (IOException unused) {
                            }
                        }
                    } finally {
                        if (!d7.f654a) {
                            try {
                                d7.a();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
        } finally {
            ((io.sentry.internal.debugmeta.b) this.f5563d).K(O02);
        }
    }

    @Override // fe.InterfaceC3305b
    public void h(long j10, C2951b c2951b, C2957h c2957h) {
        Zd.f fVar = (Zd.f) this.f5561b;
        fVar.v();
        long currentTimeMillis = System.currentTimeMillis();
        fVar.q(c2957h, j10, "m", Zd.f.r(c2951b.z()));
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        C2914i0 c2914i0 = fVar.f19306b;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i(B.l("Persisted user merge in ", currentTimeMillis2, "ms"), null, new Object[0]);
        }
    }

    @Override // fe.InterfaceC3305b
    public void i(ie.g gVar, HashSet hashSet) {
        k.b("We should only track keys for filtered queries.", !gVar.f47158b.h());
        fe.d b7 = ((fe.e) this.f5562c).b(gVar);
        k.b("We only expect tracked keys for currently-active queries.", b7 != null && b7.f44686e);
        Zd.f fVar = (Zd.f) this.f5561b;
        long j10 = b7.f44682a;
        C2914i0 c2914i0 = fVar.f19306b;
        fVar.v();
        long currentTimeMillis = System.currentTimeMillis();
        String valueOf = String.valueOf(j10);
        SQLiteDatabase sQLiteDatabase = fVar.f19305a;
        sQLiteDatabase.delete("trackedKeys", "id = ?", new String[]{valueOf});
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            le.c cVar = (le.c) it.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put(User.JsonKeys.ID, Long.valueOf(j10));
            contentValues.put("key", cVar.f51393a);
            sQLiteDatabase.insertWithOnConflict("trackedKeys", null, contentValues, 5);
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i("Set " + hashSet.size() + " tracked query keys for tracked query " + j10 + " in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
    }

    @Override // fe.InterfaceC3305b
    public void j(C2957h c2957h, r rVar) {
        fe.d dVar;
        fe.e eVar = (fe.e) this.f5562c;
        if (eVar.f44690a.y(c2957h, fe.e.f44688f) != null) {
            return;
        }
        Zd.f fVar = (Zd.f) this.f5561b;
        fVar.v();
        fVar.u(c2957h, rVar, false);
        if (eVar.f44690a.n(c2957h, fe.e.f44687e) != null) {
            return;
        }
        ie.g a2 = ie.g.a(c2957h);
        fe.d b7 = eVar.b(a2);
        if (b7 == null) {
            long j10 = eVar.f44693d;
            eVar.f44693d = 1 + j10;
            dVar = new fe.d(j10, a2, System.currentTimeMillis(), true, false);
        } else {
            k.b("This should have been handled above!", !b7.f44685d);
            dVar = new fe.d(b7.f44682a, b7.f44683b, b7.f44684c, true, b7.f44686e);
        }
        eVar.f(dVar);
    }

    @Override // fe.InterfaceC3305b
    public void k(ie.g gVar) {
        fe.e eVar = (fe.e) this.f5562c;
        if (gVar.f47158b.h()) {
            ge.d B10 = eVar.f44690a.B(gVar.f47157a);
            C2111q c2111q = new C2111q(15, eVar);
            B10.getClass();
            B10.r(C2957h.f42393d, c2111q, null);
            return;
        }
        eVar.getClass();
        fe.d b7 = eVar.b(fe.e.e(gVar));
        if (b7 == null || b7.f44685d) {
            return;
        }
        eVar.f(new fe.d(b7.f44682a, b7.f44683b, b7.f44684c, true, b7.f44686e));
    }

    @Override // fe.InterfaceC3305b
    public void l(ie.g gVar) {
        ((fe.e) this.f5562c).g(gVar, false);
    }

    @Override // fe.InterfaceC3305b
    public void m(C2957h c2957h, C2951b c2951b) {
        Zd.f fVar = (Zd.f) this.f5561b;
        C2914i0 c2914i0 = fVar.f19306b;
        fVar.v();
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it = c2951b.f42370a.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            i10 += fVar.m(c2957h.n((C2957h) entry.getKey()));
            i11 += fVar.o(c2957h.n((C2957h) entry.getKey()), (r) entry.getValue());
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            String c2957h2 = c2957h.toString();
            StringBuilder k10 = j0.f.k(i11, i10, "Persisted a total of ", " rows and deleted ", " rows for a merge at ");
            k10.append(c2957h2);
            k10.append(" in ");
            k10.append(currentTimeMillis2);
            k10.append("ms");
            c2914i0.i(k10.toString(), null, new Object[0]);
        }
        s();
    }

    @Override // fe.InterfaceC3305b
    public void n(ie.g gVar) {
        ((fe.e) this.f5562c).g(gVar, true);
    }

    @Override // fe.InterfaceC3305b
    public void o() {
        Zd.f fVar = (Zd.f) this.f5561b;
        fVar.v();
        long currentTimeMillis = System.currentTimeMillis();
        int delete = fVar.f19305a.delete("writes", null, null);
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        C2914i0 c2914i0 = fVar.f19306b;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i("Deleted " + delete + " (all) write(s) in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
    }

    @Override // fe.InterfaceC3305b
    public void p(long j10) {
        Zd.f fVar = (Zd.f) this.f5561b;
        fVar.v();
        long currentTimeMillis = System.currentTimeMillis();
        int delete = fVar.f19305a.delete("writes", "id = ?", new String[]{String.valueOf(j10)});
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        C2914i0 c2914i0 = fVar.f19306b;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i("Deleted " + delete + " write(s) with writeId " + j10 + " in " + currentTimeMillis2 + "ms", null, new Object[0]);
        }
    }

    @Override // fe.InterfaceC3305b
    public N1.b q(ie.g gVar) {
        HashSet<le.c> hashSet;
        boolean z5;
        fe.d dVar;
        Zd.f fVar = (Zd.f) this.f5561b;
        fe.e eVar = (fe.e) this.f5562c;
        boolean d7 = eVar.d(gVar);
        C2957h c2957h = gVar.f47157a;
        ie.f fVar2 = gVar.f47158b;
        if (d7) {
            fe.d b7 = eVar.b(gVar);
            hashSet = (fVar2.h() || b7 == null || !b7.f44685d) ? null : fVar.h(Collections.singleton(Long.valueOf(b7.f44682a)));
            z5 = true;
        } else {
            k.b("Path is fully complete.", !eVar.d(ie.g.a(c2957h)));
            hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            Map map = (Map) eVar.f44690a.s(c2957h);
            if (map != null) {
                for (fe.d dVar2 : map.values()) {
                    if (!dVar2.f44683b.f47158b.h()) {
                        hashSet2.add(Long.valueOf(dVar2.f44682a));
                    }
                }
            }
            if (!hashSet2.isEmpty()) {
                hashSet.addAll(eVar.f44691b.h(hashSet2));
            }
            for (Map.Entry entry : eVar.f44690a.B(c2957h).f45322b) {
                le.c cVar = (le.c) entry.getKey();
                Object obj = ((ge.d) entry.getValue()).f45321a;
                if (obj != null && (dVar = (fe.d) ((Map) obj).get(ie.f.f47148i)) != null && dVar.f44685d) {
                    hashSet.add(cVar);
                }
            }
            z5 = false;
        }
        r f6 = fVar.f(c2957h);
        if (hashSet == null) {
            return new N1.b(new l(f6, fVar2.f47155g), z5, false);
        }
        r rVar = j.f51404e;
        for (le.c cVar2 : hashSet) {
            rVar = rVar.v(cVar2, f6.B0(cVar2));
        }
        return new N1.b(new l(rVar, fVar2.f47155g), z5, true);
    }

    @Override // fe.InterfaceC3305b
    public void r(ie.g gVar, r rVar) {
        Zd.f fVar = (Zd.f) this.f5561b;
        ie.f fVar2 = gVar.f47158b;
        C2957h c2957h = gVar.f47157a;
        if (fVar2.h()) {
            fVar.v();
            fVar.u(c2957h, rVar, false);
        } else {
            fVar.v();
            fVar.u(c2957h, rVar, true);
        }
        k(gVar);
        s();
    }

    public void s() {
        ge.d dVar;
        Object obj;
        boolean z5;
        int i10;
        int i11;
        fe.e eVar = (fe.e) this.f5562c;
        Zd.f fVar = (Zd.f) this.f5561b;
        C2914i0 c2914i0 = (C2914i0) this.f5563d;
        long j10 = this.f5560a + 1;
        this.f5560a = j10;
        C3304a c3304a = (C3304a) this.f5564e;
        c3304a.getClass();
        long j11 = 1000;
        if (j10 > 1000) {
            if (c2914i0.p()) {
                c2914i0.i("Reached prune check threshold.", null, new Object[0]);
            }
            this.f5560a = 0L;
            long s6 = fVar.s();
            if (c2914i0.p()) {
                c2914i0.i(B.k(s6, "Cache size: "), null, new Object[0]);
            }
            boolean z6 = true;
            while (z6) {
                C2960k c2960k = fe.e.f44689g;
                long size = eVar.c(c2960k).size();
                if (s6 <= c3304a.f44676a && size <= j11) {
                    return;
                }
                ArrayList c2 = eVar.c(c2960k);
                long size2 = c2.size() - Math.min((long) Math.floor(r5 * 0.8f), j11);
                C3306c c3306c = new C3306c();
                C2914i0 c2914i02 = eVar.f44692c;
                if (c2914i02.p()) {
                    c2914i02.i("Pruning old queries.  Prunable: " + c2.size() + " Count to prune: " + size2, null, new Object[0]);
                }
                Collections.sort(c2, new C1.g(11));
                int i12 = 0;
                while (i12 < size2) {
                    fe.d dVar2 = (fe.d) c2.get(i12);
                    C2957h c2957h = dVar2.f44683b.f47157a;
                    C2960k c2960k2 = C3306c.f44677b;
                    ge.d dVar3 = c3306c.f44681a;
                    if (dVar3.y(c2957h, c2960k2) != null) {
                        throw new IllegalArgumentException("Can't prune path that was kept previously!");
                    }
                    if (dVar3.y(c2957h, C3306c.f44678c) == null) {
                        c3306c = new C3306c(dVar3.A(c2957h, C3306c.f44679d));
                    }
                    ie.g e10 = fe.e.e(dVar2.f44683b);
                    C2957h c2957h2 = e10.f47157a;
                    fe.d b7 = eVar.b(e10);
                    k.b("Query must exist to be removed.", b7 != null);
                    Zd.f fVar2 = eVar.f44691b;
                    int i13 = i12;
                    C3304a c3304a2 = c3304a;
                    long j12 = b7.f44682a;
                    fVar2.v();
                    String valueOf = String.valueOf(j12);
                    SQLiteDatabase sQLiteDatabase = fVar2.f19305a;
                    sQLiteDatabase.delete("trackedQueries", "id = ?", new String[]{valueOf});
                    sQLiteDatabase.delete("trackedKeys", "id = ?", new String[]{valueOf});
                    Map map = (Map) eVar.f44690a.s(c2957h2);
                    map.remove(e10.f47158b);
                    if (map.isEmpty()) {
                        eVar.f44690a = eVar.f44690a.x(c2957h2);
                    }
                    i12 = i13 + 1;
                    c3304a = c3304a2;
                }
                C3304a c3304a3 = c3304a;
                for (int i14 = (int) size2; i14 < c2.size(); i14++) {
                    C2957h c2957h3 = ((fe.d) c2.get(i14)).f44683b.f47157a;
                    C2960k c2960k3 = C3306c.f44677b;
                    ge.d dVar4 = c3306c.f44681a;
                    if (dVar4.y(c2957h3, c2960k3) == null) {
                        c3306c = new C3306c(dVar4.A(c2957h3, C3306c.f44680e));
                    }
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = eVar.f44690a.iterator();
                while (it.hasNext()) {
                    for (fe.d dVar5 : ((Map) ((Map.Entry) it.next()).getValue()).values()) {
                        if (dVar5.f44686e) {
                            arrayList.add(dVar5);
                        }
                    }
                }
                if (c2914i02.p()) {
                    c2914i02.i("Unprunable queries: " + arrayList.size(), null, new Object[0]);
                }
                Iterator it2 = arrayList.iterator();
                C3306c c3306c2 = c3306c;
                while (true) {
                    boolean hasNext = it2.hasNext();
                    dVar = c3306c2.f44681a;
                    if (!hasNext) {
                        break;
                    }
                    C2957h c2957h4 = ((fe.d) it2.next()).f44683b.f47157a;
                    if (dVar.y(c2957h4, C3306c.f44677b) == null) {
                        c3306c2 = new C3306c(dVar.A(c2957h4, C3306c.f44680e));
                    }
                }
                if (dVar.f()) {
                    C2957h c2957h5 = C2957h.f42393d;
                    C2914i0 c2914i03 = fVar.f19306b;
                    if (dVar.f()) {
                        fVar.v();
                        long currentTimeMillis = System.currentTimeMillis();
                        Cursor g8 = fVar.g(c2957h5, new String[]{"rowid", "path"});
                        ge.d dVar6 = new ge.d(null);
                        ge.d dVar7 = new ge.d(null);
                        while (g8.moveToNext()) {
                            long j13 = g8.getLong(0);
                            C2957h c2957h6 = new C2957h(g8.getString(1));
                            if (c2957h5.t(c2957h6)) {
                                C2957h z10 = C2957h.z(c2957h5, c2957h6);
                                Boolean bool = (Boolean) dVar.w(z10);
                                if (bool == null || !bool.booleanValue()) {
                                    Boolean bool2 = (Boolean) dVar.w(z10);
                                    if (bool2 == null || bool2.booleanValue()) {
                                        c2914i03.x("We are pruning at " + c2957h5 + " and have data at " + c2957h6 + " that isn't marked for pruning or keeping. Ignoring.");
                                    } else {
                                        dVar7 = dVar7.z(z10, Long.valueOf(j13));
                                    }
                                } else {
                                    dVar6 = dVar6.z(z10, Long.valueOf(j13));
                                }
                            } else {
                                c2914i03.x("We are pruning at " + c2957h5 + " but we have data stored higher up at " + c2957h6 + ". Ignoring.");
                            }
                        }
                        if (dVar6.isEmpty()) {
                            i10 = 0;
                            i11 = 0;
                        } else {
                            ge.d dVar8 = dVar6;
                            ge.d dVar9 = dVar7;
                            ArrayList arrayList2 = new ArrayList();
                            C2957h c2957h7 = C2957h.f42393d;
                            fVar.l(c2957h5, c2957h7, dVar8, dVar9, c3306c2, arrayList2);
                            ArrayList arrayList3 = new ArrayList();
                            dVar8.r(c2957h7, new C0398g(8, arrayList3), null);
                            fVar.f19305a.delete("serverCache", "rowid IN (" + Zd.f.b(arrayList3) + ")", null);
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                ge.e eVar2 = (ge.e) it3.next();
                                fVar.o(c2957h5.n((C2957h) eVar2.f45323a), (r) eVar2.f45324b);
                            }
                            i10 = arrayList3.size();
                            i11 = arrayList2.size();
                        }
                        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                        if (c2914i03.p()) {
                            Locale locale = Locale.US;
                            c2914i03.i(C.l(currentTimeMillis2, "ms", j0.f.k(i10, i11, "Pruned ", " rows with ", " nodes resaved in ")), null, new Object[0]);
                        }
                    }
                } else {
                    z6 = false;
                }
                s6 = fVar.s();
                if (c2914i0.p()) {
                    z5 = false;
                    obj = null;
                    c2914i0.i(B.k(s6, "Cache size after prune: "), null, new Object[0]);
                } else {
                    obj = null;
                    z5 = false;
                }
                c3304a = c3304a3;
                j11 = 1000;
            }
        }
    }

    public synchronized A6.e t() {
        try {
            if (((A6.e) this.f5564e) == null) {
                this.f5564e = A6.e.h((File) this.f5562c, this.f5560a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (A6.e) this.f5564e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (r2 < java.lang.Math.max(0, ((java.lang.Integer) nc.AbstractC4427z.f52969j.a(null)).intValue())) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009c, code lost:
    
        if (r2 >= java.lang.Math.max(0, ((java.lang.Integer) nc.AbstractC4427z.f52969j.a(null)).intValue())) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean u(long r11, com.google.android.gms.internal.measurement.F4 r13) {
        /*
            r10 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r13)
            java.lang.Object r0 = r10.f5563d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 != 0) goto L10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.f5563d = r0
        L10:
            java.lang.Object r0 = r10.f5562c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 != 0) goto L1d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.f5562c = r0
        L1d:
            java.lang.Object r0 = r10.f5563d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L4a
            java.lang.Object r0 = r10.f5563d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r1)
            com.google.android.gms.internal.measurement.F4 r0 = (com.google.android.gms.internal.measurement.F4) r0
            long r2 = r0.z()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            r6 = 60
            long r2 = r2 / r6
            long r2 = r2 / r6
            long r8 = r13.z()
            long r8 = r8 / r4
            long r8 = r8 / r6
            long r8 = r8 / r6
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 == 0) goto L4a
            goto Ld7
        L4a:
            long r2 = r10.f5560a
            int r0 = r13.l()
            long r4 = (long) r0
            long r2 = r2 + r4
            java.lang.Object r0 = r10.f5564e
            nc.E1 r0 = (nc.E1) r0
            nc.f r4 = r0.f0()
            nc.y r5 = nc.AbstractC4427z.f52941Y0
            r6 = 0
            boolean r4 = r4.M(r6, r5)
            if (r4 == 0) goto L86
            java.lang.Object r4 = r10.f5563d
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L9f
            r0.f0()
            nc.y r4 = nc.AbstractC4427z.f52969j
            java.lang.Object r4 = r4.a(r6)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r4 = java.lang.Math.max(r1, r4)
            long r4 = (long) r4
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 >= 0) goto Ld7
            goto L9f
        L86:
            r0.f0()
            nc.y r4 = nc.AbstractC4427z.f52969j
            java.lang.Object r4 = r4.a(r6)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r4 = java.lang.Math.max(r1, r4)
            long r4 = (long) r4
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L9f
            goto Ld7
        L9f:
            r10.f5560a = r2
            java.lang.Object r2 = r10.f5563d
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r13)
            java.lang.Object r13 = r10.f5562c
            java.util.ArrayList r13 = (java.util.ArrayList) r13
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            r13.add(r11)
            java.lang.Object r11 = r10.f5561b
            com.google.android.gms.internal.measurement.N4 r11 = (com.google.android.gms.internal.measurement.N4) r11
            if (r11 != 0) goto Lba
            goto Lbe
        Lba:
            java.lang.String r6 = r11.s()
        Lbe:
            java.lang.Object r11 = r10.f5563d
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            int r11 = r11.size()
            nc.f r12 = r0.f0()
            nc.y r13 = nc.AbstractC4427z.f52972k
            int r12 = r12.K(r6, r13)
            r13 = 1
            int r12 = java.lang.Math.max(r13, r12)
            if (r11 < r12) goto Ld8
        Ld7:
            return r1
        Ld8:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: G6.d.u(long, com.google.android.gms.internal.measurement.F4):boolean");
    }
}
