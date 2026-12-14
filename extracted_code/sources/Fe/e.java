package fe;

import A.B;
import Zd.f;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import dc.C2914i0;
import de.C2957h;
import de.C2960k;
import ge.k;
import ie.g;
import io.sentry.protocol.User;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final C2960k f44687e = new C2960k(13);

    /* renamed from: f, reason: collision with root package name */
    public static final C2960k f44688f = new C2960k(14);

    /* renamed from: g, reason: collision with root package name */
    public static final C2960k f44689g = new C2960k(15);

    /* renamed from: a, reason: collision with root package name */
    public ge.d f44690a = new ge.d(null);

    /* renamed from: b, reason: collision with root package name */
    public final f f44691b;

    /* renamed from: c, reason: collision with root package name */
    public final C2914i0 f44692c;

    /* renamed from: d, reason: collision with root package name */
    public long f44693d;

    public e(f fVar, C2914i0 c2914i0, C2960k c2960k) {
        this.f44693d = 0L;
        this.f44691b = fVar;
        this.f44692c = c2914i0;
        try {
            fVar.a();
            fVar.n(System.currentTimeMillis());
            fVar.f19305a.setTransactionSuccessful();
            fVar.d();
            C2914i0 c2914i02 = fVar.f19306b;
            String[] strArr = {User.JsonKeys.ID, "path", "queryParams", "lastUse", "complete", AppMeasurementSdk.ConditionalUserProperty.ACTIVE};
            long currentTimeMillis = System.currentTimeMillis();
            Cursor query = fVar.f19305a.query("trackedQueries", strArr, null, null, null, null, User.JsonKeys.ID);
            ArrayList arrayList = new ArrayList();
            while (query.moveToNext()) {
                try {
                    try {
                        arrayList.add(new d(query.getLong(0), g.b(new C2957h(query.getString(1)), kc.d.H(query.getString(2))), query.getLong(3), query.getInt(4) != 0, query.getInt(5) != 0));
                    } catch (IOException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (Throwable th2) {
                    query.close();
                    throw th2;
                }
            }
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (c2914i02.p()) {
                Locale locale = Locale.US;
                c2914i02.i("Loaded " + arrayList.size() + " tracked queries in " + currentTimeMillis2 + "ms", null, new Object[0]);
            }
            query.close();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                this.f44693d = Math.max(dVar.f44682a + 1, this.f44693d);
                a(dVar);
            }
        } catch (Throwable th3) {
            fVar.d();
            throw th3;
        }
    }

    public static g e(g gVar) {
        return gVar.f47158b.h() ? g.a(gVar.f47157a) : gVar;
    }

    public final void a(d dVar) {
        g gVar = dVar.f44683b;
        boolean z5 = true;
        k.b("Can't have tracked non-default query that loads all data", !gVar.f47158b.h() || gVar.c());
        ge.d dVar2 = this.f44690a;
        C2957h c2957h = gVar.f47157a;
        ie.f fVar = gVar.f47158b;
        Map map = (Map) dVar2.s(c2957h);
        if (map == null) {
            map = new HashMap();
            this.f44690a = this.f44690a.z(gVar.f47157a, map);
        }
        d dVar3 = (d) map.get(fVar);
        if (dVar3 != null && dVar3.f44682a != dVar.f44682a) {
            z5 = false;
        }
        k.c(z5);
        map.put(fVar, dVar);
    }

    public final d b(g gVar) {
        g e10 = e(gVar);
        Map map = (Map) this.f44690a.s(e10.f47157a);
        if (map != null) {
            return (d) map.get(e10.f47158b);
        }
        return null;
    }

    public final ArrayList c(ge.g gVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f44690a.iterator();
        while (it.hasNext()) {
            for (d dVar : ((Map) ((Map.Entry) it.next()).getValue()).values()) {
                if (gVar.h(dVar)) {
                    arrayList.add(dVar);
                }
            }
        }
        return arrayList;
    }

    public final boolean d(g gVar) {
        Map map;
        C2957h c2957h = gVar.f47157a;
        ie.f fVar = gVar.f47158b;
        if (this.f44690a.n(c2957h, f44687e) != null) {
            return true;
        }
        return !fVar.h() && (map = (Map) this.f44690a.s(c2957h)) != null && map.containsKey(fVar) && ((d) map.get(fVar)).f44685d;
    }

    public final void f(d dVar) {
        a(dVar);
        f fVar = this.f44691b;
        C2914i0 c2914i0 = fVar.f19306b;
        fVar.v();
        long currentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put(User.JsonKeys.ID, Long.valueOf(dVar.f44682a));
        g gVar = dVar.f44683b;
        contentValues.put("path", f.k(gVar.f47157a));
        ie.f fVar2 = gVar.f47158b;
        if (fVar2.f47156h == null) {
            try {
                fVar2.f47156h = kc.d.L(fVar2.b());
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
        contentValues.put("queryParams", fVar2.f47156h);
        contentValues.put("lastUse", Long.valueOf(dVar.f44684c));
        contentValues.put("complete", Boolean.valueOf(dVar.f44685d));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.valueOf(dVar.f44686e));
        fVar.f19305a.insertWithOnConflict("trackedQueries", null, contentValues, 5);
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (c2914i0.p()) {
            Locale locale = Locale.US;
            c2914i0.i(B.l("Saved new tracked query in ", currentTimeMillis2, "ms"), null, new Object[0]);
        }
    }

    public final void g(g gVar, boolean z5) {
        d dVar;
        g e10 = e(gVar);
        d b7 = b(e10);
        long currentTimeMillis = System.currentTimeMillis();
        if (b7 != null) {
            long j10 = b7.f44682a;
            g gVar2 = b7.f44683b;
            boolean z6 = b7.f44685d;
            if (gVar2.f47158b.h() && !gVar2.c()) {
                throw new IllegalArgumentException("Can't create TrackedQuery for a non-default query that loads all data");
            }
            dVar = new d(j10, gVar2, currentTimeMillis, z6, z5);
        } else {
            k.b("If we're setting the query to inactive, we should already be tracking it!", z5);
            long j11 = this.f44693d;
            this.f44693d = 1 + j11;
            dVar = new d(j11, e10, currentTimeMillis, false, z5);
        }
        f(dVar);
    }
}
