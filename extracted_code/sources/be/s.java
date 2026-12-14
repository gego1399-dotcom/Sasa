package be;

import A.B;
import C2.C0216i;
import Rj.J;
import dc.C2912h0;
import dc.C2914i0;
import de.C2957h;
import dk.z;
import fe.C3304a;
import io.sentry.O;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import md.K;
import org.mp4parser.boxes.threegpp.ts26244.AuthorBox;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: H, reason: collision with root package name */
    public static long f23045H;

    /* renamed from: A, reason: collision with root package name */
    public String f23046A;

    /* renamed from: F, reason: collision with root package name */
    public long f23051F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f23052G;

    /* renamed from: a, reason: collision with root package name */
    public final de.p f23053a;

    /* renamed from: b, reason: collision with root package name */
    public final R6.p f23054b;

    /* renamed from: c, reason: collision with root package name */
    public String f23055c;

    /* renamed from: f, reason: collision with root package name */
    public long f23058f;

    /* renamed from: g, reason: collision with root package name */
    public C0216i f23059g;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f23064l;
    public final ArrayList m;
    public final HashMap n;

    /* renamed from: o, reason: collision with root package name */
    public final ConcurrentHashMap f23065o;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f23066p;

    /* renamed from: q, reason: collision with root package name */
    public String f23067q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f23068r;

    /* renamed from: s, reason: collision with root package name */
    public String f23069s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f23070t;
    public final C1519a u;

    /* renamed from: v, reason: collision with root package name */
    public final Ag.b f23071v;

    /* renamed from: w, reason: collision with root package name */
    public final Ag.b f23072w;

    /* renamed from: x, reason: collision with root package name */
    public final ScheduledExecutorService f23073x;

    /* renamed from: y, reason: collision with root package name */
    public final C2914i0 f23074y;

    /* renamed from: z, reason: collision with root package name */
    public final ce.a f23075z;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f23056d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public boolean f23057e = true;

    /* renamed from: h, reason: collision with root package name */
    public m f23060h = m.f23022a;

    /* renamed from: i, reason: collision with root package name */
    public long f23061i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f23062j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f23063k = 0;

    /* renamed from: B, reason: collision with root package name */
    public long f23047B = 0;

    /* renamed from: C, reason: collision with root package name */
    public int f23048C = 0;

    /* renamed from: D, reason: collision with root package name */
    public int f23049D = 0;

    /* renamed from: E, reason: collision with root package name */
    public ScheduledFuture f23050E = null;

    public s(C1519a c1519a, R6.p pVar, de.p pVar2) {
        this.f23053a = pVar2;
        this.u = c1519a;
        ScheduledExecutorService scheduledExecutorService = c1519a.f22990a;
        this.f23073x = scheduledExecutorService;
        this.f23071v = c1519a.f22991b;
        this.f23072w = c1519a.f22992c;
        this.f23054b = pVar;
        this.f23066p = new HashMap();
        this.f23064l = new HashMap();
        this.n = new HashMap();
        this.f23065o = new ConcurrentHashMap();
        this.m = new ArrayList();
        O o3 = c1519a.f22993d;
        this.f23075z = new ce.a(scheduledExecutorService, new C2914i0(10, o3, (Object) null, "ConnectionRetryHelper"));
        long j10 = f23045H;
        f23045H = 1 + j10;
        this.f23074y = new C2914i0(10, o3, B.k(j10, "pc_"), "PersistentConnection");
        this.f23046A = null;
        b();
    }

    public final boolean a() {
        m mVar = this.f23060h;
        return mVar == m.f23025d || mVar == m.f23026e;
    }

    public final void b() {
        if (!d()) {
            if (this.f23056d.contains("connection_idle")) {
                kotlin.jvm.internal.j.O(!d(), "", new Object[0]);
                h("connection_idle");
                return;
            }
            return;
        }
        ScheduledFuture scheduledFuture = this.f23050E;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f23050E = this.f23073x.schedule(new Dc.f(14, this), 60000L, TimeUnit.MILLISECONDS);
    }

    public final void c(String str) {
        C2914i0 c2914i0 = this.f23074y;
        if (c2914i0.p()) {
            c2914i0.i("Connection interrupted for: ".concat(str), null, new Object[0]);
        }
        this.f23056d.add(str);
        C0216i c0216i = this.f23059g;
        ce.a aVar = this.f23075z;
        if (c0216i != null) {
            c0216i.e(2);
            this.f23059g = null;
        } else {
            C2914i0 c2914i02 = aVar.f23714b;
            if (aVar.f23720h != null) {
                c2914i02.i("Cancelling existing retry attempt", null, new Object[0]);
                aVar.f23720h.cancel(false);
                aVar.f23720h = null;
            } else {
                c2914i02.i("No existing retry attempt to cancel", null, new Object[0]);
            }
            aVar.f23721i = 0L;
            this.f23060h = m.f23022a;
        }
        aVar.f23722j = true;
        aVar.f23721i = 0L;
    }

    public final boolean d() {
        return this.f23066p.isEmpty() && this.f23065o.isEmpty() && this.f23064l.isEmpty() && !this.f23052G && this.n.isEmpty();
    }

    public final void e(String str, ArrayList arrayList, Object obj, String str2, u uVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("p", kotlin.jvm.internal.j.b0(arrayList));
        hashMap.put("d", obj);
        if (str2 != null) {
            hashMap.put("h", str2);
        }
        long j10 = this.f23061i;
        this.f23061i = 1 + j10;
        Long valueOf = Long.valueOf(j10);
        q qVar = new q();
        qVar.f23039a = str;
        qVar.f23040b = hashMap;
        qVar.f23041c = uVar;
        this.n.put(valueOf, qVar);
        if (this.f23060h == m.f23026e) {
            n(j10);
        }
        this.f23051F = System.currentTimeMillis();
        b();
    }

    public final p f(r rVar) {
        C2914i0 c2914i0 = this.f23074y;
        if (c2914i0.p()) {
            c2914i0.i("removing query " + rVar, null, new Object[0]);
        }
        HashMap hashMap = this.f23066p;
        if (hashMap.containsKey(rVar)) {
            p pVar = (p) hashMap.get(rVar);
            hashMap.remove(rVar);
            b();
            return pVar;
        }
        if (c2914i0.p()) {
            c2914i0.i("Trying to remove listener for QuerySpec " + rVar + " but no listener exists.", null, new Object[0]);
        }
        return null;
    }

    public final void g() {
        m mVar = this.f23060h;
        kotlin.jvm.internal.j.O(mVar == m.f23026e, "Should be connected if we're restoring state, but we are: %s", mVar);
        C2914i0 c2914i0 = this.f23074y;
        if (c2914i0.p()) {
            c2914i0.i("Restoring outstanding listens", null, new Object[0]);
        }
        for (p pVar : this.f23066p.values()) {
            if (c2914i0.p()) {
                c2914i0.i("Restoring listen " + pVar.f23036b, null, new Object[0]);
            }
            l(pVar);
        }
        if (c2914i0.p()) {
            c2914i0.i("Restoring writes.", null, new Object[0]);
        }
        ArrayList arrayList = new ArrayList(this.n.keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n(((Long) it.next()).longValue());
        }
        ArrayList arrayList2 = this.m;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            n nVar = (n) it2.next();
            m(nVar.f23028a, nVar.f23029b, nVar.f23030c, nVar.f23031d);
        }
        arrayList2.clear();
        if (c2914i0.p()) {
            c2914i0.i("Restoring reads.", null, new Object[0]);
        }
        ArrayList arrayList3 = new ArrayList(this.f23065o.keySet());
        Collections.sort(arrayList3);
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            k((Long) it3.next());
        }
    }

    public final void h(String str) {
        C2914i0 c2914i0 = this.f23074y;
        if (c2914i0.p()) {
            c2914i0.i("Connection no longer interrupted for: ".concat(str), null, new Object[0]);
        }
        HashSet hashSet = this.f23056d;
        hashSet.remove(str);
        if (hashSet.size() == 0 && this.f23060h == m.f23022a) {
            p();
        }
    }

    public final void i(final boolean z5) {
        if (this.f23069s == null) {
            g();
            return;
        }
        kotlin.jvm.internal.j.O(a(), "Must be connected to send auth, but was: %s", this.f23060h);
        C2914i0 c2914i0 = this.f23074y;
        if (c2914i0.p()) {
            c2914i0.i("Sending app check.", null, new Object[0]);
        }
        l lVar = new l() { // from class: be.d
            @Override // be.l
            public final void a(Map map) {
                String str = (String) map.get("s");
                boolean equals = str.equals("ok");
                s sVar = s.this;
                if (equals) {
                    sVar.f23049D = 0;
                } else {
                    sVar.f23069s = null;
                    sVar.f23070t = true;
                    sVar.f23074y.i(B.o("App check failed: ", str, " (", (String) map.get("d"), ")"), null, new Object[0]);
                }
                if (z5) {
                    sVar.g();
                }
            }
        };
        HashMap hashMap = new HashMap();
        kotlin.jvm.internal.j.O(this.f23069s != null, "App check token must be set!", new Object[0]);
        hashMap.put("token", this.f23069s);
        o("appcheck", true, hashMap, lVar);
    }

    public final void j(boolean z5) {
        kotlin.jvm.internal.j.O(a(), "Must be connected to send auth, but was: %s", this.f23060h);
        C2914i0 c2914i0 = this.f23074y;
        C2912h0 c2912h0 = null;
        if (c2914i0.p()) {
            c2914i0.i("Sending auth.", null, new Object[0]);
        }
        l hVar = new h(this, z5);
        HashMap hashMap = new HashMap();
        String str = this.f23067q;
        if (str.startsWith("gauth|")) {
            try {
                HashMap H4 = kc.d.H(str.substring(6));
                c2912h0 = new C2912h0(19, (String) H4.get("token"), (Map) H4.get(AuthorBox.TYPE), false);
            } catch (IOException e10) {
                throw new RuntimeException("Failed to parse gauth token", e10);
            }
        }
        if (c2912h0 == null) {
            hashMap.put("cred", this.f23067q);
            o(AuthorBox.TYPE, true, hashMap, hVar);
            return;
        }
        hashMap.put("cred", (String) c2912h0.f42119b);
        Map map = (Map) c2912h0.f42120c;
        if (map != null) {
            hashMap.put("authvar", map);
        }
        o("gauth", true, hashMap, hVar);
    }

    public final void k(Long l10) {
        kotlin.jvm.internal.j.O(this.f23060h == m.f23026e, "sendGet called when we can't send gets", new Object[0]);
        o oVar = (o) this.f23065o.get(l10);
        if (oVar.f23034c) {
            C2914i0 c2914i0 = this.f23074y;
            if (c2914i0.p()) {
                c2914i0.i("get" + l10 + " cancelled, ignoring.", null, new Object[0]);
                return;
            }
        } else {
            oVar.f23034c = true;
        }
        o("g", false, oVar.f23032a, new j(this, l10, oVar));
    }

    public final void l(p pVar) {
        z zVar;
        HashMap hashMap = new HashMap();
        hashMap.put("p", kotlin.jvm.internal.j.b0(pVar.f23036b.f23043a));
        Long l10 = pVar.f23038d;
        if (l10 != null) {
            hashMap.put("q", pVar.f23036b.f23044b);
            hashMap.put("t", l10);
        }
        ie.h hVar = (ie.h) pVar.f23037c.f42361a;
        hashMap.put("h", ((le.l) ((N1.b) hVar.f47161c.f31783b).f10485c).f51406a.g0());
        if (J.r(((le.l) ((N1.b) hVar.f47161c.f31783b).f10485c).f51406a) > 1024) {
            le.r rVar = ((le.l) ((N1.b) hVar.f47161c.f31783b).f10485c).f51406a;
            C3304a c3304a = new C3304a();
            c3304a.f44676a = Math.max(512L, (long) Math.sqrt(J.r(rVar) * 100));
            if (rVar.isEmpty()) {
                zVar = new z(1, Collections.EMPTY_LIST, Collections.singletonList(""));
            } else {
                N0.c cVar = new N0.c(c3304a);
                ArrayList arrayList = (ArrayList) cVar.f10477g;
                z.a(rVar, cVar);
                ge.k.b("Can't finish hashing in the middle processing a child", cVar.f10472b == 0);
                if (((StringBuilder) cVar.f10474d) != null) {
                    cVar.d();
                }
                arrayList.add("");
                zVar = new z(1, (ArrayList) cVar.f10476f, arrayList);
            }
            List unmodifiableList = Collections.unmodifiableList(zVar.f42922a);
            ArrayList arrayList2 = new ArrayList(unmodifiableList.size());
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C2957h) it.next()).f());
            }
            List unmodifiableList2 = Collections.unmodifiableList(zVar.f42923b);
            if (arrayList2.size() != unmodifiableList2.size() - 1) {
                throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = Collections.unmodifiableList(arrayList2).iterator();
            while (it2.hasNext()) {
                arrayList3.add(kotlin.jvm.internal.j.b0((List) it2.next()));
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("hs", Collections.unmodifiableList(unmodifiableList2));
            hashMap2.put("ps", arrayList3);
            hashMap.put("ch", hashMap2);
        }
        o("q", false, hashMap, new k(this, pVar));
    }

    public final void m(String str, ArrayList arrayList, Object obj, u uVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("p", kotlin.jvm.internal.j.b0(arrayList));
        hashMap.put("d", obj);
        o(str, false, hashMap, new g(0, uVar));
    }

    public final void n(long j10) {
        kotlin.jvm.internal.j.O(this.f23060h == m.f23026e, "sendPut called when we can't send writes (we're disconnected or writes are paused).", new Object[0]);
        q qVar = (q) this.n.get(Long.valueOf(j10));
        u uVar = qVar.f23041c;
        String str = qVar.f23039a;
        qVar.f23042d = true;
        o(str, false, qVar.f23040b, new i(this, str, j10, qVar, uVar));
    }

    public final void o(String str, boolean z5, Map map, l lVar) {
        String[] strArr;
        long j10 = this.f23063k;
        this.f23063k = 1 + j10;
        HashMap hashMap = new HashMap();
        hashMap.put("r", Long.valueOf(j10));
        hashMap.put("a", str);
        hashMap.put("b", map);
        C0216i c0216i = this.f23059g;
        c0216i.getClass();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("t", "d");
        hashMap2.put("d", hashMap);
        C2914i0 c2914i0 = (C2914i0) c0216i.f2349e;
        if (c0216i.f2345a != 2) {
            c2914i0.i("Tried to send on an unconnected connection", null, new Object[0]);
        } else {
            if (z5) {
                c2914i0.i("Sending data (contents hidden)", null, new Object[0]);
            } else {
                c2914i0.i("Sending data: %s", null, hashMap2);
            }
            x xVar = (x) c0216i.f2347c;
            xVar.e();
            try {
                String L10 = kc.d.L(hashMap2);
                if (L10.length() <= 16384) {
                    strArr = new String[]{L10};
                } else {
                    ArrayList arrayList = new ArrayList();
                    int i10 = 0;
                    while (i10 < L10.length()) {
                        int i11 = i10 + 16384;
                        arrayList.add(L10.substring(i10, Math.min(i11, L10.length())));
                        i10 = i11;
                    }
                    strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                }
                if (strArr.length > 1) {
                    xVar.f23084a.q("" + strArr.length);
                }
                for (String str2 : strArr) {
                    xVar.f23084a.q(str2);
                }
            } catch (IOException e10) {
                xVar.f23093j.j("Failed to serialize message: " + hashMap2.toString(), e10);
                xVar.f();
            }
        }
        this.f23064l.put(Long.valueOf(j10), lVar);
    }

    public final void p() {
        if (this.f23056d.size() == 0) {
            m mVar = this.f23060h;
            kotlin.jvm.internal.j.O(mVar == m.f23022a, "Not in disconnected state: %s", mVar);
            boolean z5 = this.f23068r;
            boolean z6 = this.f23070t;
            this.f23074y.i("Scheduling connection attempt", null, new Object[0]);
            this.f23068r = false;
            this.f23070t = false;
            RunnableC1520b runnableC1520b = new RunnableC1520b(this, z5, z6);
            ce.a aVar = this.f23075z;
            C2914i0 c2914i0 = aVar.f23714b;
            K k10 = new K(20, aVar, runnableC1520b, false);
            if (aVar.f23720h != null) {
                c2914i0.i("Cancelling previous scheduled retry", null, new Object[0]);
                aVar.f23720h.cancel(false);
                aVar.f23720h = null;
            }
            long j10 = 0;
            if (!aVar.f23722j) {
                long j11 = aVar.f23721i;
                if (j11 == 0) {
                    aVar.f23721i = aVar.f23715c;
                } else {
                    aVar.f23721i = Math.min((long) (j11 * aVar.f23718f), aVar.f23716d);
                }
                double d7 = aVar.f23717e;
                double d8 = aVar.f23721i;
                j10 = (long) ((aVar.f23719g.nextDouble() * d7 * d8) + ((1.0d - d7) * d8));
            }
            aVar.f23722j = false;
            c2914i0.i("Scheduling retry in %dms", null, Long.valueOf(j10));
            aVar.f23720h = aVar.f23713a.schedule(k10, j10, TimeUnit.MILLISECONDS);
        }
    }
}
