package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class W2 {

    /* renamed from: a, reason: collision with root package name */
    public final B.V0 f30040a;

    /* renamed from: b, reason: collision with root package name */
    public B.V0 f30041b;

    /* renamed from: c, reason: collision with root package name */
    public final C5066c f30042c;

    /* renamed from: d, reason: collision with root package name */
    public final M2 f30043d;

    public W2() {
        B.V0 v02 = new B.V0(26);
        this.f30040a = v02;
        this.f30041b = ((B.V0) v02.f1077b).O();
        this.f30042c = new C5066c(24);
        this.f30043d = new M2(6);
        CallableC2114a callableC2114a = new CallableC2114a(1, this);
        V2 v22 = (V2) v02.f1079d;
        ((HashMap) v22.f30021b).put("internal.registerCallback", callableC2114a);
        ((HashMap) v22.f30021b).put("internal.eventLogger", new CallableC2114a(0, this));
    }

    public final boolean a(C2124b c2124b) {
        C5066c c5066c = this.f30042c;
        try {
            c5066c.f56856b = c2124b;
            c5066c.f56857c = c2124b.clone();
            ((ArrayList) c5066c.f56858d).clear();
            ((B.V0) this.f30040a.f1078c).Q("runtime.counter", new C2305t1(Double.valueOf(0.0d)));
            this.f30043d.f(this.f30041b.O(), c5066c);
            if (((C2124b) c5066c.f56857c).equals((C2124b) c5066c.f56856b)) {
                return !((ArrayList) c5066c.f56858d).isEmpty();
            }
            return true;
        } catch (Throwable th2) {
            throw new C2238m3(th2);
        }
    }

    public final void b(C2120a5 c2120a5) {
        U1 u12;
        try {
            B.V0 v02 = this.f30040a;
            this.f30041b = ((B.V0) v02.f1077b).O();
            if (v02.L(this.f30041b, (C2130b5[]) c2120a5.s().toArray(new C2130b5[0])) instanceof Y0) {
                throw new IllegalStateException("Program loading failed");
            }
            for (Z4 z42 : c2120a5.t().s()) {
                List t9 = z42.t();
                String s6 = z42.s();
                Iterator it = t9.iterator();
                while (it.hasNext()) {
                    G2 L10 = v02.L(this.f30041b, (C2130b5) it.next());
                    if (!(L10 instanceof D2)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    B.V0 v03 = this.f30041b;
                    if (v03.P(s6)) {
                        G2 S6 = v03.S(s6);
                        if (!(S6 instanceof U1)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(s6)));
                        }
                        u12 = (U1) S6;
                    } else {
                        u12 = null;
                    }
                    if (u12 == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(s6)));
                    }
                    u12.b(this.f30041b, Collections.singletonList(L10));
                }
            }
        } catch (Throwable th2) {
            throw new C2238m3(th2);
        }
    }
}
