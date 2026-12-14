package P;

import d1.C2830a;
import h1.InterfaceC3529h;
import kotlin.collections.CollectionsKt;
import q1.AbstractC4632d;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f11871a = kotlin.text.p.i1(10, "H");

    public static final long a(d1.M m, InterfaceC4633e interfaceC4633e, InterfaceC3529h interfaceC3529h, String str, int i10) {
        C2830a a2 = d1.D.a(str, m, AbstractC4632d.b(0, 0, 15), interfaceC4633e, interfaceC3529h, CollectionsKt.emptyList(), i10, 64);
        return (W.o(a2.f41654a.h()) << 32) | (W.o(a2.b()) & 4294967295L);
    }
}
