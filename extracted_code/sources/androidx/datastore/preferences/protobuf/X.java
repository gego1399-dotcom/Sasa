package androidx.datastore.preferences.protobuf;

import g0.AbstractC3328c;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class X {

    /* renamed from: c, reason: collision with root package name */
    public static final X f21243c = new X();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f21245b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final J f21244a = new J();

    public final a0 a(Class cls) {
        a0 w6;
        Class cls2;
        B.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f21245b;
        a0 a0Var = (a0) concurrentHashMap.get(cls);
        if (a0Var != null) {
            return a0Var;
        }
        J j10 = this.f21244a;
        j10.getClass();
        Class cls3 = b0.f21254a;
        if (!AbstractC1290y.class.isAssignableFrom(cls) && (cls2 = b0.f21254a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        Z a2 = ((I) j10.f21218a).a(cls);
        int i10 = a2.f21252d;
        AbstractC1267a abstractC1267a = a2.f21249a;
        if ((i10 & 2) == 2) {
            if (AbstractC1290y.class.isAssignableFrom(cls)) {
                w6 = S.j(b0.f21256c, r.f21319a, abstractC1267a);
            } else {
                f0 f0Var = b0.f21255b;
                C1283q c1283q = r.f21320b;
                if (c1283q == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                w6 = S.j(f0Var, c1283q, abstractC1267a);
            }
        } else if (AbstractC1290y.class.isAssignableFrom(cls)) {
            C1283q c1283q2 = null;
            T t9 = U.f21242b;
            F f6 = G.f21215b;
            h0 h0Var = b0.f21256c;
            if (AbstractC3328c.d(a2.a()) != 1) {
                c1283q2 = r.f21319a;
            }
            C1283q c1283q3 = c1283q2;
            M m = N.f21223b;
            if (!(a2 instanceof Z)) {
                int[] iArr = Q.n;
                a2.getClass();
                throw new ClassCastException();
            }
            w6 = Q.w(a2, t9, f6, h0Var, c1283q3, m);
        } else {
            C1283q c1283q4 = null;
            T t10 = U.f21241a;
            F f10 = G.f21214a;
            f0 f0Var2 = b0.f21255b;
            if (AbstractC3328c.d(a2.a()) != 1 && (c1283q4 = r.f21320b) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            C1283q c1283q5 = c1283q4;
            M m6 = N.f21222a;
            if (!(a2 instanceof Z)) {
                int[] iArr2 = Q.n;
                a2.getClass();
                throw new ClassCastException();
            }
            w6 = Q.w(a2, t10, f10, f0Var2, c1283q5, m6);
        }
        a0 a0Var2 = (a0) concurrentHashMap.putIfAbsent(cls, w6);
        return a0Var2 != null ? a0Var2 : w6;
    }
}
