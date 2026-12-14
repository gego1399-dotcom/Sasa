package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import md.AbstractRunnableC4227c;
import md.C4244u;

/* loaded from: classes.dex */
public final /* synthetic */ class B5 implements gd.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29604a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29605b;

    public /* synthetic */ B5(int i10, Object obj) {
        this.f29604a = i10;
        this.f29605b = obj;
    }

    @Override // gd.s
    public final Object get() {
        int i10 = this.f29604a;
        Object obj = this.f29605b;
        switch (i10) {
            case 0:
                Object obj2 = C2369z5.f30519j;
                return new C2282q7((ArrayList) obj);
            default:
                C2212j7 c2212j7 = (C2212j7) obj;
                md.U u = (md.U) c2212j7.f30274c.get();
                u.getClass();
                U5 u52 = (U5) c2212j7.f30273b.get();
                u52.getClass();
                C4244u d7 = md.M.d(AbstractRunnableC4227c.p(u52.d(), S5.class, Z6.f30120c, u), new D6(2, c2212j7), u);
                d7.z(new N6(4, d7), u);
                return d7;
        }
    }
}
