package com.google.android.gms.internal.measurement;

import S0.C0871h0;
import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Pair;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import md.AbstractRunnableC4227c;
import md.C4225a;
import md.C4243t;
import md.C4244u;

/* loaded from: classes.dex */
public final class G6 {

    /* renamed from: i, reason: collision with root package name */
    public static final E0 f29689i = new E0(5);

    /* renamed from: j, reason: collision with root package name */
    public static final C2350x6 f29690j;

    /* renamed from: a, reason: collision with root package name */
    public volatile Kl.e f29691a;

    /* renamed from: b, reason: collision with root package name */
    public final C2369z5 f29692b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29693c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29694d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f29695e;

    /* renamed from: f, reason: collision with root package name */
    public final hd.S f29696f;

    /* renamed from: g, reason: collision with root package name */
    public final E0 f29697g;

    /* renamed from: h, reason: collision with root package name */
    public final C2142c7 f29698h;

    static {
        C2206j1 c2206j1 = C2206j1.f30265c;
        int i10 = hd.S.f46242c;
        f29690j = new C2350x6(c2206j1, false, hd.s0.f46331j);
    }

    public G6(C2369z5 c2369z5, C2350x6 c2350x6) {
        this.f29692b = c2369z5;
        Context context = c2369z5.f30523b;
        String str = c2350x6.f30500d;
        if (str == null) {
            str = (String) c2350x6.f30497a.apply(context);
            c2350x6.f30500d = str;
        }
        this.f29693c = str;
        this.f29694d = "";
        this.f29695e = c2350x6.f30498b;
        this.f29696f = c2350x6.f30499c;
        this.f29691a = null;
        this.f29697g = new E0(6);
        this.f29698h = new C2142c7(c2369z5, str);
    }

    public final Kl.e a() {
        Kl.e eVar;
        Kl.e eVar2 = this.f29691a;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (this) {
            try {
                eVar = this.f29691a;
                if (eVar == null) {
                    StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                    try {
                        Kl.e a2 = this.f29698h.a();
                        StrictMode.setThreadPolicy(allowThreadDiskWrites);
                        int i10 = ((C2132b7) a2.f9295e).f30156b - 2;
                        if (i10 != 15 && i10 != 16) {
                            C2369z5 c2369z5 = this.f29692b;
                            c2369z5.f30528g.a();
                            if (this.f29695e || this.f29698h.b() || !((String) a2.f9292b).isEmpty()) {
                                ((md.X) c2369z5.a()).execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.E6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C4225a b7;
                                        G6 g62 = G6.this;
                                        Kl.e a10 = g62.a();
                                        String str = (String) a10.f9292b;
                                        C2369z5 c2369z52 = g62.f29692b;
                                        gd.s sVar = c2369z52.f30525d;
                                        Y6 b8 = c2369z52.f30528g.b();
                                        boolean z5 = b8.f30101i;
                                        if (b8.f30102j) {
                                            if (A2.k.a0(str) && !z5) {
                                                md.P p10 = md.P.f51802b;
                                                return;
                                            }
                                            K5 t9 = N5.t();
                                            C2132b7 c2132b7 = (C2132b7) a10.f9295e;
                                            int i11 = c2132b7.f30155a;
                                            L5 s6 = M5.s();
                                            s6.i(i11);
                                            s6.j(c2132b7.f30156b);
                                            t9.j((M5) s6.f());
                                            if (!A2.k.a0(str)) {
                                                t9.i(str);
                                            }
                                            if (z5) {
                                                t9.k(g62.f29693c);
                                            }
                                            b7 = ((U5) sVar.get()).c((N5) t9.f());
                                        } else {
                                            if (A2.k.a0(str)) {
                                                md.P p11 = md.P.f51802b;
                                                return;
                                            }
                                            b7 = ((U5) sVar.get()).b(str);
                                        }
                                        AbstractRunnableC4227c.q(b7, S5.class, new A6(0, g62), c2369z52.a());
                                    }
                                });
                                c2369z5.f30522a.T((V) a2.f9293c, this.f29696f, this.f29693c);
                                if (!this.f29694d.equals("")) {
                                    final int i11 = 1;
                                    ((md.X) c2369z5.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.z6

                                        /* renamed from: b, reason: collision with root package name */
                                        public final /* synthetic */ G6 f30532b;

                                        {
                                            this.f30532b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C2369z5 c2369z52;
                                            boolean z5;
                                            gd.o oVar;
                                            gd.o oVar2;
                                            md.G g8;
                                            int i12 = 2;
                                            int i13 = 0;
                                            switch (i11) {
                                                case 0:
                                                    this.f30532b.b();
                                                    return;
                                                case 1:
                                                    G6 g62 = this.f30532b;
                                                    C2369z5 c2369z53 = g62.f29692b;
                                                    String str = g62.f29693c;
                                                    R7 r7 = M6.f29832a;
                                                    Object obj = L7.f29813a;
                                                    byte b7 = (byte) (((byte) 2) | 1);
                                                    Context context = c2369z53.f30523b;
                                                    Pattern pattern = AbstractC2321u7.f30451a;
                                                    vd.l lVar = new vd.l(context);
                                                    lVar.r("phenotype");
                                                    lVar.s("all_accounts.pb");
                                                    Uri t9 = lVar.t();
                                                    if (t9 == null) {
                                                        throw new NullPointerException("Null uri");
                                                    }
                                                    C2261o6 t10 = C2261o6.t();
                                                    if (t10 == null) {
                                                        throw new NullPointerException("Null schema");
                                                    }
                                                    R7 r72 = M6.f29832a;
                                                    r72.getClass();
                                                    gd.o oVar3 = new gd.o(r72);
                                                    byte b8 = (byte) (b7 | 2);
                                                    hd.F f6 = hd.J.f46228b;
                                                    hd.l0 l0Var = hd.l0.f46302e;
                                                    if (b8 != 3) {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        if ((b8 & 1) == 0) {
                                                            sb2.append(" useGeneratedExtensionRegistry");
                                                        }
                                                        if ((2 & b8) == 0) {
                                                            sb2.append(" enableTracing");
                                                        }
                                                        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                                                    }
                                                    I7 i72 = new I7(t9, t10, oVar3, l0Var);
                                                    Km.f fVar = M6.f29834c;
                                                    if (fVar == null) {
                                                        synchronized (M6.f29833b) {
                                                            try {
                                                                fVar = M6.f29834c;
                                                                if (fVar == null) {
                                                                    HashMap hashMap = new HashMap();
                                                                    md.U a10 = c2369z53.a();
                                                                    C2282q7 c2282q7 = (C2282q7) c2369z53.f30527f.get();
                                                                    z5 = true;
                                                                    M7 m72 = M7.f29835a;
                                                                    c2369z52 = c2369z53;
                                                                    oVar = oVar3;
                                                                    P4.y.i("There is already a factory registered for the ID %s", "singleproc", !hashMap.containsKey("singleproc"));
                                                                    hashMap.put("singleproc", m72);
                                                                    Km.f fVar2 = new Km.f(a10, c2282q7, hashMap);
                                                                    M6.f29834c = fVar2;
                                                                    fVar = fVar2;
                                                                } else {
                                                                    c2369z52 = c2369z53;
                                                                    z5 = true;
                                                                    oVar = oVar3;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } else {
                                                        c2369z52 = c2369z53;
                                                        z5 = true;
                                                        oVar = oVar3;
                                                    }
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f9360b;
                                                    Pair pair = (Pair) concurrentHashMap.get(t9);
                                                    if (pair == null) {
                                                        P4.y.i("Uri must be hierarchical: %s", t9, t9.isHierarchical());
                                                        String lastPathSegment = t9.getLastPathSegment();
                                                        if (lastPathSegment == null) {
                                                            lastPathSegment = "";
                                                        }
                                                        int lastIndexOf = lastPathSegment.lastIndexOf(46);
                                                        P4.y.i("Uri extension must be .pb: %s", t9, (lastIndexOf == -1 ? "" : lastPathSegment.substring(lastIndexOf + 1)).equals("pb"));
                                                        M7 m73 = (M7) ((HashMap) fVar.f9364f).get("singleproc");
                                                        P4.y.i("No XDataStoreVariantFactory registered for ID %s", "singleproc", m73 != null ? z5 : false);
                                                        String lastPathSegment2 = t9.getLastPathSegment();
                                                        String str2 = lastPathSegment2 != null ? lastPathSegment2 : "";
                                                        int lastIndexOf2 = str2.lastIndexOf(46);
                                                        if (lastIndexOf2 != -1) {
                                                            str2 = str2.substring(0, lastIndexOf2);
                                                        }
                                                        String str3 = str2;
                                                        C4243t e10 = md.M.e(md.M.b(t9), (T5) fVar.f9363e, md.D.f51784a);
                                                        Executor executor = (Executor) fVar.f9361c;
                                                        C2282q7 c2282q72 = (C2282q7) fVar.f9362d;
                                                        m73.getClass();
                                                        oVar2 = oVar;
                                                        K7 k72 = new K7(new C0871h0(str3, md.M.b(t9), new S7(t10, C2155e0.a()), executor, c2282q72, oVar, new L7()), e10);
                                                        if (!l0Var.isEmpty()) {
                                                            P6 p62 = new P6(z5 ? 1 : 0, l0Var, executor);
                                                            synchronized (k72.f29792g) {
                                                                k72.f29794i.add(p62);
                                                            }
                                                        }
                                                        pair = Pair.create(k72, i72);
                                                        Pair pair2 = (Pair) concurrentHashMap.putIfAbsent(t9, pair);
                                                        if (pair2 != null) {
                                                            pair = pair2;
                                                        }
                                                    } else {
                                                        oVar2 = oVar;
                                                    }
                                                    K7 k73 = (K7) pair.first;
                                                    I7 i73 = (I7) pair.second;
                                                    if (i72.equals(i73)) {
                                                        C4244u a11 = k73.a(new D6(1, str), c2369z52.a());
                                                        a11.z(new B6(g62, a11, 0), c2369z52.a());
                                                        return;
                                                    }
                                                    String C9 = Rd.A0.C("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", C2261o6.class.getSimpleName(), t9);
                                                    P4.y.i(C9, Param.URI, t9.equals(i73.f29746a));
                                                    P4.y.i(C9, "schema", t10.equals(i73.f29747b));
                                                    P4.y.i(C9, "handler", oVar2.equals(i73.f29748c));
                                                    P4.y.i(C9, "migrations", l0Var.equals(i73.f29749d));
                                                    P4.y.i(C9, "variantConfig", obj.equals(obj));
                                                    throw new IllegalArgumentException(Rd.A0.C(C9, SystemUtils.UNKNOWN));
                                                default:
                                                    G6 g63 = this.f30532b;
                                                    S6 s6 = g63.f29692b.f30530i;
                                                    boolean z6 = g63.f29695e;
                                                    C6 c62 = C6.f29615a;
                                                    X6 x62 = (X6) s6.f29963c.get();
                                                    if (x62 == null && !z6) {
                                                        md.P p10 = md.P.f51802b;
                                                        return;
                                                    }
                                                    if ((s6.f29965e & 64) == 0) {
                                                        CopyOnWriteArrayList copyOnWriteArrayList = s6.f29966f;
                                                        synchronized (copyOnWriteArrayList) {
                                                            try {
                                                                int i14 = s6.f29965e;
                                                                if ((i14 & 64) == 0) {
                                                                    copyOnWriteArrayList.add(c62);
                                                                    s6.f29965e = i14 | 64;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    }
                                                    if (s6.f29968h == null) {
                                                        synchronized (s6.f29967g) {
                                                            try {
                                                                if (s6.f29968h == null) {
                                                                    if (x62 == null) {
                                                                        x62 = Q6.f29940a;
                                                                    }
                                                                    Context context2 = s6.f29961a;
                                                                    if (AbstractC2280q5.f(context2)) {
                                                                        md.G e11 = ((U5) s6.f29964d.get()).e(new R6(s6, x62));
                                                                        s6.f29968h = e11;
                                                                        g8 = e11;
                                                                    } else {
                                                                        O6 o62 = O6.f29851b;
                                                                        gd.s sVar = s6.f29962b;
                                                                        md.G e12 = md.M.e(AbstractC2280q5.e(context2, Executors.callable(o62, null), (Executor) sVar.get()), new P6(i13, s6, x62), (Executor) sVar.get());
                                                                        s6.f29968h = e12;
                                                                        g8 = e12;
                                                                    }
                                                                    g8.z(new N6(i12, g8), (Executor) s6.f29962b.get());
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                }
                                if (this.f29698h.b()) {
                                    final int i12 = 2;
                                    ((md.X) c2369z5.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.z6

                                        /* renamed from: b, reason: collision with root package name */
                                        public final /* synthetic */ G6 f30532b;

                                        {
                                            this.f30532b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C2369z5 c2369z52;
                                            boolean z5;
                                            gd.o oVar;
                                            gd.o oVar2;
                                            md.G g8;
                                            int i122 = 2;
                                            int i13 = 0;
                                            switch (i12) {
                                                case 0:
                                                    this.f30532b.b();
                                                    return;
                                                case 1:
                                                    G6 g62 = this.f30532b;
                                                    C2369z5 c2369z53 = g62.f29692b;
                                                    String str = g62.f29693c;
                                                    R7 r7 = M6.f29832a;
                                                    Object obj = L7.f29813a;
                                                    byte b7 = (byte) (((byte) 2) | 1);
                                                    Context context = c2369z53.f30523b;
                                                    Pattern pattern = AbstractC2321u7.f30451a;
                                                    vd.l lVar = new vd.l(context);
                                                    lVar.r("phenotype");
                                                    lVar.s("all_accounts.pb");
                                                    Uri t9 = lVar.t();
                                                    if (t9 == null) {
                                                        throw new NullPointerException("Null uri");
                                                    }
                                                    C2261o6 t10 = C2261o6.t();
                                                    if (t10 == null) {
                                                        throw new NullPointerException("Null schema");
                                                    }
                                                    R7 r72 = M6.f29832a;
                                                    r72.getClass();
                                                    gd.o oVar3 = new gd.o(r72);
                                                    byte b8 = (byte) (b7 | 2);
                                                    hd.F f6 = hd.J.f46228b;
                                                    hd.l0 l0Var = hd.l0.f46302e;
                                                    if (b8 != 3) {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        if ((b8 & 1) == 0) {
                                                            sb2.append(" useGeneratedExtensionRegistry");
                                                        }
                                                        if ((2 & b8) == 0) {
                                                            sb2.append(" enableTracing");
                                                        }
                                                        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                                                    }
                                                    I7 i72 = new I7(t9, t10, oVar3, l0Var);
                                                    Km.f fVar = M6.f29834c;
                                                    if (fVar == null) {
                                                        synchronized (M6.f29833b) {
                                                            try {
                                                                fVar = M6.f29834c;
                                                                if (fVar == null) {
                                                                    HashMap hashMap = new HashMap();
                                                                    md.U a10 = c2369z53.a();
                                                                    C2282q7 c2282q7 = (C2282q7) c2369z53.f30527f.get();
                                                                    z5 = true;
                                                                    M7 m72 = M7.f29835a;
                                                                    c2369z52 = c2369z53;
                                                                    oVar = oVar3;
                                                                    P4.y.i("There is already a factory registered for the ID %s", "singleproc", !hashMap.containsKey("singleproc"));
                                                                    hashMap.put("singleproc", m72);
                                                                    Km.f fVar2 = new Km.f(a10, c2282q7, hashMap);
                                                                    M6.f29834c = fVar2;
                                                                    fVar = fVar2;
                                                                } else {
                                                                    c2369z52 = c2369z53;
                                                                    z5 = true;
                                                                    oVar = oVar3;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } else {
                                                        c2369z52 = c2369z53;
                                                        z5 = true;
                                                        oVar = oVar3;
                                                    }
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f9360b;
                                                    Pair pair = (Pair) concurrentHashMap.get(t9);
                                                    if (pair == null) {
                                                        P4.y.i("Uri must be hierarchical: %s", t9, t9.isHierarchical());
                                                        String lastPathSegment = t9.getLastPathSegment();
                                                        if (lastPathSegment == null) {
                                                            lastPathSegment = "";
                                                        }
                                                        int lastIndexOf = lastPathSegment.lastIndexOf(46);
                                                        P4.y.i("Uri extension must be .pb: %s", t9, (lastIndexOf == -1 ? "" : lastPathSegment.substring(lastIndexOf + 1)).equals("pb"));
                                                        M7 m73 = (M7) ((HashMap) fVar.f9364f).get("singleproc");
                                                        P4.y.i("No XDataStoreVariantFactory registered for ID %s", "singleproc", m73 != null ? z5 : false);
                                                        String lastPathSegment2 = t9.getLastPathSegment();
                                                        String str2 = lastPathSegment2 != null ? lastPathSegment2 : "";
                                                        int lastIndexOf2 = str2.lastIndexOf(46);
                                                        if (lastIndexOf2 != -1) {
                                                            str2 = str2.substring(0, lastIndexOf2);
                                                        }
                                                        String str3 = str2;
                                                        C4243t e10 = md.M.e(md.M.b(t9), (T5) fVar.f9363e, md.D.f51784a);
                                                        Executor executor = (Executor) fVar.f9361c;
                                                        C2282q7 c2282q72 = (C2282q7) fVar.f9362d;
                                                        m73.getClass();
                                                        oVar2 = oVar;
                                                        K7 k72 = new K7(new C0871h0(str3, md.M.b(t9), new S7(t10, C2155e0.a()), executor, c2282q72, oVar, new L7()), e10);
                                                        if (!l0Var.isEmpty()) {
                                                            P6 p62 = new P6(z5 ? 1 : 0, l0Var, executor);
                                                            synchronized (k72.f29792g) {
                                                                k72.f29794i.add(p62);
                                                            }
                                                        }
                                                        pair = Pair.create(k72, i72);
                                                        Pair pair2 = (Pair) concurrentHashMap.putIfAbsent(t9, pair);
                                                        if (pair2 != null) {
                                                            pair = pair2;
                                                        }
                                                    } else {
                                                        oVar2 = oVar;
                                                    }
                                                    K7 k73 = (K7) pair.first;
                                                    I7 i73 = (I7) pair.second;
                                                    if (i72.equals(i73)) {
                                                        C4244u a11 = k73.a(new D6(1, str), c2369z52.a());
                                                        a11.z(new B6(g62, a11, 0), c2369z52.a());
                                                        return;
                                                    }
                                                    String C9 = Rd.A0.C("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", C2261o6.class.getSimpleName(), t9);
                                                    P4.y.i(C9, Param.URI, t9.equals(i73.f29746a));
                                                    P4.y.i(C9, "schema", t10.equals(i73.f29747b));
                                                    P4.y.i(C9, "handler", oVar2.equals(i73.f29748c));
                                                    P4.y.i(C9, "migrations", l0Var.equals(i73.f29749d));
                                                    P4.y.i(C9, "variantConfig", obj.equals(obj));
                                                    throw new IllegalArgumentException(Rd.A0.C(C9, SystemUtils.UNKNOWN));
                                                default:
                                                    G6 g63 = this.f30532b;
                                                    S6 s6 = g63.f29692b.f30530i;
                                                    boolean z6 = g63.f29695e;
                                                    C6 c62 = C6.f29615a;
                                                    X6 x62 = (X6) s6.f29963c.get();
                                                    if (x62 == null && !z6) {
                                                        md.P p10 = md.P.f51802b;
                                                        return;
                                                    }
                                                    if ((s6.f29965e & 64) == 0) {
                                                        CopyOnWriteArrayList copyOnWriteArrayList = s6.f29966f;
                                                        synchronized (copyOnWriteArrayList) {
                                                            try {
                                                                int i14 = s6.f29965e;
                                                                if ((i14 & 64) == 0) {
                                                                    copyOnWriteArrayList.add(c62);
                                                                    s6.f29965e = i14 | 64;
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    }
                                                    if (s6.f29968h == null) {
                                                        synchronized (s6.f29967g) {
                                                            try {
                                                                if (s6.f29968h == null) {
                                                                    if (x62 == null) {
                                                                        x62 = Q6.f29940a;
                                                                    }
                                                                    Context context2 = s6.f29961a;
                                                                    if (AbstractC2280q5.f(context2)) {
                                                                        md.G e11 = ((U5) s6.f29964d.get()).e(new R6(s6, x62));
                                                                        s6.f29968h = e11;
                                                                        g8 = e11;
                                                                    } else {
                                                                        O6 o62 = O6.f29851b;
                                                                        gd.s sVar = s6.f29962b;
                                                                        md.G e12 = md.M.e(AbstractC2280q5.e(context2, Executors.callable(o62, null), (Executor) sVar.get()), new P6(i13, s6, x62), (Executor) sVar.get());
                                                                        s6.f29968h = e12;
                                                                        g8 = e12;
                                                                    }
                                                                    g8.z(new N6(i122, g8), (Executor) s6.f29962b.get());
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                }
                            } else {
                                final int i13 = 0;
                                ((md.X) c2369z5.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.z6

                                    /* renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ G6 f30532b;

                                    {
                                        this.f30532b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C2369z5 c2369z52;
                                        boolean z5;
                                        gd.o oVar;
                                        gd.o oVar2;
                                        md.G g8;
                                        int i122 = 2;
                                        int i132 = 0;
                                        switch (i13) {
                                            case 0:
                                                this.f30532b.b();
                                                return;
                                            case 1:
                                                G6 g62 = this.f30532b;
                                                C2369z5 c2369z53 = g62.f29692b;
                                                String str = g62.f29693c;
                                                R7 r7 = M6.f29832a;
                                                Object obj = L7.f29813a;
                                                byte b7 = (byte) (((byte) 2) | 1);
                                                Context context = c2369z53.f30523b;
                                                Pattern pattern = AbstractC2321u7.f30451a;
                                                vd.l lVar = new vd.l(context);
                                                lVar.r("phenotype");
                                                lVar.s("all_accounts.pb");
                                                Uri t9 = lVar.t();
                                                if (t9 == null) {
                                                    throw new NullPointerException("Null uri");
                                                }
                                                C2261o6 t10 = C2261o6.t();
                                                if (t10 == null) {
                                                    throw new NullPointerException("Null schema");
                                                }
                                                R7 r72 = M6.f29832a;
                                                r72.getClass();
                                                gd.o oVar3 = new gd.o(r72);
                                                byte b8 = (byte) (b7 | 2);
                                                hd.F f6 = hd.J.f46228b;
                                                hd.l0 l0Var = hd.l0.f46302e;
                                                if (b8 != 3) {
                                                    StringBuilder sb2 = new StringBuilder();
                                                    if ((b8 & 1) == 0) {
                                                        sb2.append(" useGeneratedExtensionRegistry");
                                                    }
                                                    if ((2 & b8) == 0) {
                                                        sb2.append(" enableTracing");
                                                    }
                                                    throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                                                }
                                                I7 i72 = new I7(t9, t10, oVar3, l0Var);
                                                Km.f fVar = M6.f29834c;
                                                if (fVar == null) {
                                                    synchronized (M6.f29833b) {
                                                        try {
                                                            fVar = M6.f29834c;
                                                            if (fVar == null) {
                                                                HashMap hashMap = new HashMap();
                                                                md.U a10 = c2369z53.a();
                                                                C2282q7 c2282q7 = (C2282q7) c2369z53.f30527f.get();
                                                                z5 = true;
                                                                M7 m72 = M7.f29835a;
                                                                c2369z52 = c2369z53;
                                                                oVar = oVar3;
                                                                P4.y.i("There is already a factory registered for the ID %s", "singleproc", !hashMap.containsKey("singleproc"));
                                                                hashMap.put("singleproc", m72);
                                                                Km.f fVar2 = new Km.f(a10, c2282q7, hashMap);
                                                                M6.f29834c = fVar2;
                                                                fVar = fVar2;
                                                            } else {
                                                                c2369z52 = c2369z53;
                                                                z5 = true;
                                                                oVar = oVar3;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                } else {
                                                    c2369z52 = c2369z53;
                                                    z5 = true;
                                                    oVar = oVar3;
                                                }
                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f9360b;
                                                Pair pair = (Pair) concurrentHashMap.get(t9);
                                                if (pair == null) {
                                                    P4.y.i("Uri must be hierarchical: %s", t9, t9.isHierarchical());
                                                    String lastPathSegment = t9.getLastPathSegment();
                                                    if (lastPathSegment == null) {
                                                        lastPathSegment = "";
                                                    }
                                                    int lastIndexOf = lastPathSegment.lastIndexOf(46);
                                                    P4.y.i("Uri extension must be .pb: %s", t9, (lastIndexOf == -1 ? "" : lastPathSegment.substring(lastIndexOf + 1)).equals("pb"));
                                                    M7 m73 = (M7) ((HashMap) fVar.f9364f).get("singleproc");
                                                    P4.y.i("No XDataStoreVariantFactory registered for ID %s", "singleproc", m73 != null ? z5 : false);
                                                    String lastPathSegment2 = t9.getLastPathSegment();
                                                    String str2 = lastPathSegment2 != null ? lastPathSegment2 : "";
                                                    int lastIndexOf2 = str2.lastIndexOf(46);
                                                    if (lastIndexOf2 != -1) {
                                                        str2 = str2.substring(0, lastIndexOf2);
                                                    }
                                                    String str3 = str2;
                                                    C4243t e10 = md.M.e(md.M.b(t9), (T5) fVar.f9363e, md.D.f51784a);
                                                    Executor executor = (Executor) fVar.f9361c;
                                                    C2282q7 c2282q72 = (C2282q7) fVar.f9362d;
                                                    m73.getClass();
                                                    oVar2 = oVar;
                                                    K7 k72 = new K7(new C0871h0(str3, md.M.b(t9), new S7(t10, C2155e0.a()), executor, c2282q72, oVar, new L7()), e10);
                                                    if (!l0Var.isEmpty()) {
                                                        P6 p62 = new P6(z5 ? 1 : 0, l0Var, executor);
                                                        synchronized (k72.f29792g) {
                                                            k72.f29794i.add(p62);
                                                        }
                                                    }
                                                    pair = Pair.create(k72, i72);
                                                    Pair pair2 = (Pair) concurrentHashMap.putIfAbsent(t9, pair);
                                                    if (pair2 != null) {
                                                        pair = pair2;
                                                    }
                                                } else {
                                                    oVar2 = oVar;
                                                }
                                                K7 k73 = (K7) pair.first;
                                                I7 i73 = (I7) pair.second;
                                                if (i72.equals(i73)) {
                                                    C4244u a11 = k73.a(new D6(1, str), c2369z52.a());
                                                    a11.z(new B6(g62, a11, 0), c2369z52.a());
                                                    return;
                                                }
                                                String C9 = Rd.A0.C("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", C2261o6.class.getSimpleName(), t9);
                                                P4.y.i(C9, Param.URI, t9.equals(i73.f29746a));
                                                P4.y.i(C9, "schema", t10.equals(i73.f29747b));
                                                P4.y.i(C9, "handler", oVar2.equals(i73.f29748c));
                                                P4.y.i(C9, "migrations", l0Var.equals(i73.f29749d));
                                                P4.y.i(C9, "variantConfig", obj.equals(obj));
                                                throw new IllegalArgumentException(Rd.A0.C(C9, SystemUtils.UNKNOWN));
                                            default:
                                                G6 g63 = this.f30532b;
                                                S6 s6 = g63.f29692b.f30530i;
                                                boolean z6 = g63.f29695e;
                                                C6 c62 = C6.f29615a;
                                                X6 x62 = (X6) s6.f29963c.get();
                                                if (x62 == null && !z6) {
                                                    md.P p10 = md.P.f51802b;
                                                    return;
                                                }
                                                if ((s6.f29965e & 64) == 0) {
                                                    CopyOnWriteArrayList copyOnWriteArrayList = s6.f29966f;
                                                    synchronized (copyOnWriteArrayList) {
                                                        try {
                                                            int i14 = s6.f29965e;
                                                            if ((i14 & 64) == 0) {
                                                                copyOnWriteArrayList.add(c62);
                                                                s6.f29965e = i14 | 64;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                }
                                                if (s6.f29968h == null) {
                                                    synchronized (s6.f29967g) {
                                                        try {
                                                            if (s6.f29968h == null) {
                                                                if (x62 == null) {
                                                                    x62 = Q6.f29940a;
                                                                }
                                                                Context context2 = s6.f29961a;
                                                                if (AbstractC2280q5.f(context2)) {
                                                                    md.G e11 = ((U5) s6.f29964d.get()).e(new R6(s6, x62));
                                                                    s6.f29968h = e11;
                                                                    g8 = e11;
                                                                } else {
                                                                    O6 o62 = O6.f29851b;
                                                                    gd.s sVar = s6.f29962b;
                                                                    md.G e12 = md.M.e(AbstractC2280q5.e(context2, Executors.callable(o62, null), (Executor) sVar.get()), new P6(i132, s6, x62), (Executor) sVar.get());
                                                                    s6.f29968h = e12;
                                                                    g8 = e12;
                                                                }
                                                                g8.z(new N6(i122, g8), (Executor) s6.f29962b.get());
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                eVar = new Kl.e(C2162e7.z(), (C2132b7) a2.f9295e);
                                if (this.f29695e || ((C2132b7) eVar.f9295e).f30156b != 17) {
                                    this.f29691a = eVar;
                                }
                            }
                        }
                        eVar = a2;
                        if (this.f29695e) {
                        }
                        this.f29691a = eVar;
                    } catch (Throwable th2) {
                        StrictMode.setThreadPolicy(allowThreadDiskWrites);
                        throw th2;
                    }
                }
            } finally {
            }
        }
        return eVar;
    }

    public final void b() {
        C2142c7 c2142c7 = this.f29698h;
        C2369z5 c2369z5 = c2142c7.f30172a;
        C4244u d7 = md.M.d(((U5) c2369z5.f30525d.get()).a(c2142c7.f30174c), Z6.f30119b, c2369z5.a());
        A6 a62 = new A6(1, c2142c7);
        C2369z5 c2369z52 = this.f29692b;
        md.M.e(d7, a62, c2369z52.a()).z(new B6(this, d7, 1), c2369z52.a());
    }
}
