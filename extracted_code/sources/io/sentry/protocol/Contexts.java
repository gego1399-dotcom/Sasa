package io.sentry.protocol;

import io.sentry.C3896y0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.z1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class Contexts implements P {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f49237a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f49238b = new AutoClosableReentrantLock();

    public Contexts() {
    }

    public void a() {
        this.f49237a.clear();
    }

    public boolean b(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.f49237a.containsKey(obj);
    }

    public Set c() {
        return this.f49237a.entrySet();
    }

    public Object d(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.f49237a.get(obj);
    }

    public C3879a e() {
        return (C3879a) y("app", C3879a.class);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Contexts) {
            return this.f49237a.equals(((Contexts) obj).f49237a);
        }
        return false;
    }

    public f f() {
        return (f) y("device", f.class);
    }

    public FeatureFlags g() {
        return (FeatureFlags) y("flags", FeatureFlags.class);
    }

    public l h() {
        return (l) y("os", l.class);
    }

    public final int hashCode() {
        return this.f49237a.hashCode();
    }

    public o i() {
        return (o) y("runtime", o.class);
    }

    public z1 j() {
        return (z1) y("trace", z1.class);
    }

    public Enumeration k() {
        return this.f49237a.keys();
    }

    public Object l(Object obj, String str) {
        if (str == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f49237a;
        return obj == null ? concurrentHashMap.remove(str) : concurrentHashMap.put(str, obj);
    }

    public void m(Contexts contexts) {
        if (contexts == null) {
            return;
        }
        this.f49237a.putAll(contexts.f49237a);
    }

    public Object n(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.f49237a.remove(obj);
    }

    public void o(C3879a c3879a) {
        l(c3879a, "app");
    }

    public void p(d dVar) {
        l(dVar, "browser");
    }

    public void q(f fVar) {
        l(fVar, "device");
    }

    public void r(FeatureFlags featureFlags) {
        l(featureFlags, "flags");
    }

    public void s(i iVar) {
        l(iVar, "gpu");
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        Enumeration k10 = k();
        int size = this.f49237a.size();
        String[] strArr = size == 0 ? io.sentry.util.a.f49592a : new String[size];
        int i10 = 0;
        while (k10.hasMoreElements()) {
            if (i10 == strArr.length) {
                strArr = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
            }
            strArr[i10] = (String) k10.nextElement();
            i10++;
        }
        if (i10 != strArr.length) {
            strArr = (String[]) Arrays.copyOf(strArr, i10);
        }
        Arrays.sort(strArr);
        for (String str : strArr) {
            Object d7 = d(str);
            if (d7 != null) {
                objectWriter.q(str).I(iLogger, d7);
            }
        }
        objectWriter.F();
    }

    public void t(l lVar) {
        l(lVar, "os");
    }

    public void u(m mVar) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49238b;
        autoClosableReentrantLock.a();
        try {
            l(mVar, "response");
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public void v(o oVar) {
        l(oVar, "runtime");
    }

    public void w(w wVar) {
        l(wVar, "spring");
    }

    public void x(z1 z1Var) {
        io.sentry.util.a.p(z1Var, "traceContext is required");
        l(z1Var, "trace");
    }

    public final Object y(String str, Class cls) {
        Object d7 = d(str);
        if (cls.isInstance(d7)) {
            return cls.cast(d7);
        }
        return null;
    }

    public Contexts(Contexts contexts) {
        for (Map.Entry entry : contexts.c()) {
            if (entry != null) {
                Object value = entry.getValue();
                if ("app".equals(entry.getKey()) && (value instanceof C3879a)) {
                    C3879a c3879a = (C3879a) value;
                    C3879a c3879a2 = new C3879a();
                    c3879a2.f49292g = c3879a.f49292g;
                    c3879a2.f49286a = c3879a.f49286a;
                    c3879a2.f49290e = c3879a.f49290e;
                    c3879a2.f49287b = c3879a.f49287b;
                    c3879a2.f49291f = c3879a.f49291f;
                    c3879a2.f49289d = c3879a.f49289d;
                    c3879a2.f49288c = c3879a.f49288c;
                    c3879a2.f49293h = io.sentry.util.a.m(c3879a.f49293h);
                    c3879a2.f49296k = c3879a.f49296k;
                    List list = c3879a.f49294i;
                    c3879a2.f49294i = list != null ? new ArrayList(list) : null;
                    c3879a2.f49295j = c3879a.f49295j;
                    c3879a2.f49297l = c3879a.f49297l;
                    c3879a2.m = c3879a.m;
                    c3879a2.n = io.sentry.util.a.m(c3879a.n);
                    o(c3879a2);
                } else if ("browser".equals(entry.getKey()) && (value instanceof d)) {
                    d dVar = (d) value;
                    d dVar2 = new d();
                    dVar2.f49310a = dVar.f49310a;
                    dVar2.f49311b = dVar.f49311b;
                    dVar2.f49312c = io.sentry.util.a.m(dVar.f49312c);
                    p(dVar2);
                } else if ("device".equals(entry.getKey()) && (value instanceof f)) {
                    f fVar = (f) value;
                    f fVar2 = new f();
                    fVar2.f49322a = fVar.f49322a;
                    fVar2.f49323b = fVar.f49323b;
                    fVar2.f49324c = fVar.f49324c;
                    fVar2.f49325d = fVar.f49325d;
                    fVar2.f49326e = fVar.f49326e;
                    fVar2.f49327f = fVar.f49327f;
                    fVar2.f49330i = fVar.f49330i;
                    fVar2.f49331j = fVar.f49331j;
                    fVar2.f49332k = fVar.f49332k;
                    fVar2.f49333l = fVar.f49333l;
                    fVar2.m = fVar.m;
                    fVar2.n = fVar.n;
                    fVar2.f49334o = fVar.f49334o;
                    fVar2.f49335p = fVar.f49335p;
                    fVar2.f49336q = fVar.f49336q;
                    fVar2.f49337r = fVar.f49337r;
                    fVar2.f49338s = fVar.f49338s;
                    fVar2.f49339t = fVar.f49339t;
                    fVar2.u = fVar.u;
                    fVar2.f49340v = fVar.f49340v;
                    fVar2.f49341w = fVar.f49341w;
                    fVar2.f49342x = fVar.f49342x;
                    fVar2.f49343y = fVar.f49343y;
                    fVar2.f49313A = fVar.f49313A;
                    fVar2.f49315C = fVar.f49315C;
                    fVar2.f49316D = fVar.f49316D;
                    fVar2.f49329h = fVar.f49329h;
                    String[] strArr = fVar.f49328g;
                    fVar2.f49328g = strArr != null ? (String[]) strArr.clone() : null;
                    fVar2.f49314B = fVar.f49314B;
                    TimeZone timeZone = fVar.f49344z;
                    fVar2.f49344z = timeZone != null ? (TimeZone) timeZone.clone() : null;
                    fVar2.f49317E = fVar.f49317E;
                    fVar2.f49318F = fVar.f49318F;
                    fVar2.f49319G = fVar.f49319G;
                    fVar2.f49320H = fVar.f49320H;
                    fVar2.f49321I = io.sentry.util.a.m(fVar.f49321I);
                    q(fVar2);
                } else if ("os".equals(entry.getKey()) && (value instanceof l)) {
                    l lVar = (l) value;
                    l lVar2 = new l();
                    lVar2.f49372a = lVar.f49372a;
                    lVar2.f49373b = lVar.f49373b;
                    lVar2.f49374c = lVar.f49374c;
                    lVar2.f49375d = lVar.f49375d;
                    lVar2.f49376e = lVar.f49376e;
                    lVar2.f49377f = lVar.f49377f;
                    lVar2.f49378g = io.sentry.util.a.m(lVar.f49378g);
                    t(lVar2);
                } else if ("runtime".equals(entry.getKey()) && (value instanceof o)) {
                    o oVar = (o) value;
                    o oVar2 = new o();
                    oVar2.f49390a = oVar.f49390a;
                    oVar2.f49391b = oVar.f49391b;
                    oVar2.f49392c = oVar.f49392c;
                    oVar2.f49393d = io.sentry.util.a.m(oVar.f49393d);
                    v(oVar2);
                } else if ("feedback".equals(entry.getKey()) && (value instanceof Feedback)) {
                    Feedback feedback = (Feedback) value;
                    Feedback feedback2 = new Feedback();
                    feedback2.f49244a = feedback.f49244a;
                    feedback2.f49245b = feedback.f49245b;
                    feedback2.f49246c = feedback.f49246c;
                    feedback2.f49247d = feedback.f49247d;
                    feedback2.f49248e = feedback.f49248e;
                    feedback2.f49249f = feedback.f49249f;
                    feedback2.f49250g = io.sentry.util.a.m(feedback.f49250g);
                    l(feedback2, "feedback");
                } else if ("gpu".equals(entry.getKey()) && (value instanceof i)) {
                    i iVar = (i) value;
                    i iVar2 = new i();
                    iVar2.f49348a = iVar.f49348a;
                    iVar2.f49349b = iVar.f49349b;
                    iVar2.f49350c = iVar.f49350c;
                    iVar2.f49351d = iVar.f49351d;
                    iVar2.f49352e = iVar.f49352e;
                    iVar2.f49353f = iVar.f49353f;
                    iVar2.f49354g = iVar.f49354g;
                    iVar2.f49355h = iVar.f49355h;
                    iVar2.f49356i = iVar.f49356i;
                    iVar2.f49357j = io.sentry.util.a.m(iVar.f49357j);
                    s(iVar2);
                } else if ("trace".equals(entry.getKey()) && (value instanceof z1)) {
                    x(new z1((z1) value));
                } else if ("profile".equals(entry.getKey()) && (value instanceof C3896y0)) {
                    C3896y0 c3896y0 = (C3896y0) value;
                    C3896y0 c3896y02 = new C3896y0();
                    c3896y02.f49700a = c3896y0.f49700a;
                    ConcurrentHashMap m = io.sentry.util.a.m(c3896y0.f49701b);
                    if (m != null) {
                        c3896y02.f49701b = m;
                    }
                    l(c3896y02, "profile");
                } else if ("response".equals(entry.getKey()) && (value instanceof m)) {
                    u(new m((m) value));
                } else if ("spring".equals(entry.getKey()) && (value instanceof w)) {
                    w(new w((w) value));
                } else if ("art".equals(entry.getKey()) && (value instanceof c)) {
                    l(new c((c) value), "art");
                } else {
                    l(value, (String) entry.getKey());
                }
            }
        }
    }
}
