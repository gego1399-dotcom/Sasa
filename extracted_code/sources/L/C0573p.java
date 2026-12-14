package L;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import q0.InterfaceC4620c;
import y.C5252J;
import y.S;

/* renamed from: L.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0573p {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4620c f9487a;

    /* renamed from: b, reason: collision with root package name */
    public final G7.b f9488b;

    /* renamed from: c, reason: collision with root package name */
    public final C5252J f9489c;

    public C0573p(InterfaceC4620c interfaceC4620c, G7.b bVar) {
        this.f9487a = interfaceC4620c;
        this.f9488b = bVar;
        long[] jArr = S.f57898a;
        this.f9489c = new C5252J();
    }

    public final Function2 a(int i10, Object obj, Object obj2) {
        C5252J c5252j = this.f9489c;
        C0572o c0572o = (C0572o) c5252j.g(obj);
        if (c0572o != null && c0572o.f9484c == i10 && Intrinsics.areEqual(c0572o.f9483b, obj2)) {
            C4557b c4557b = c0572o.f9485d;
            if (c4557b != null) {
                return c4557b;
            }
            C4557b c4557b2 = new C4557b(true, 818252804, new C0571n(0, c0572o.f9486e, c0572o));
            c0572o.f9485d = c4557b2;
            return c4557b2;
        }
        C0572o c0572o2 = new C0572o(this, i10, obj, obj2);
        c5252j.m(obj, c0572o2);
        C4557b c4557b3 = c0572o2.f9485d;
        if (c4557b3 != null) {
            return c4557b3;
        }
        C4557b c4557b4 = new C4557b(true, 818252804, new C0571n(0, this, c0572o2));
        c0572o2.f9485d = c4557b4;
        return c4557b4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        C0572o c0572o = (C0572o) this.f9489c.g(obj);
        if (c0572o != null) {
            return c0572o.f9483b;
        }
        K.j jVar = (K.j) this.f9488b.invoke();
        int a2 = jVar.f8685d.a(obj);
        if (a2 != -1) {
            return jVar.b(a2);
        }
        return null;
    }
}
