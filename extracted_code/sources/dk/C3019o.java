package dk;

import kotlin.jvm.functions.Function1;
import zk.C5435f;

/* renamed from: dk.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3019o implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42852a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3020p f42853b;

    public /* synthetic */ C3019o(C3020p c3020p, int i10) {
        this.f42852a = i10;
        this.f42853b = c3020p;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f42852a) {
            case 0:
                C5435f c5435f = (C5435f) obj;
                if (c5435f != null) {
                    C3020p c3020p = this.f42853b;
                    return c3020p.j(c5435f, c3020p.i().d(c5435f, ik.b.f47208f));
                }
                C3020p.h(8);
                throw null;
            default:
                C5435f c5435f2 = (C5435f) obj;
                if (c5435f2 != null) {
                    C3020p c3020p2 = this.f42853b;
                    return c3020p2.j(c5435f2, c3020p2.i().c(c5435f2, ik.b.f47208f));
                }
                C3020p.h(4);
                throw null;
        }
    }
}
