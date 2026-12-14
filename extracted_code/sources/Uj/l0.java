package Uj;

import ak.InterfaceC1168L;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import kotlin.LazyKt;
import kotlin.jvm.internal.AbstractC4081c;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;

/* loaded from: classes.dex */
public abstract class l0 extends AbstractC0961s implements Rj.x {

    /* renamed from: l, reason: collision with root package name */
    public static final Object f16337l = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final F f16338f;

    /* renamed from: g, reason: collision with root package name */
    public final String f16339g;

    /* renamed from: h, reason: collision with root package name */
    public final String f16340h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f16341i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f16342j;

    /* renamed from: k, reason: collision with root package name */
    public final t0 f16343k;

    public l0(F f6, String str, String str2, InterfaceC1168L interfaceC1168L, Object obj) {
        this.f16338f = f6;
        this.f16339g = str;
        this.f16340h = str2;
        this.f16341i = obj;
        this.f16342j = LazyKt.a(kotlin.j.f50883a, new k0(this, 1));
        this.f16343k = v0.a(interfaceC1168L, new k0(this, 0));
    }

    public final boolean equals(Object obj) {
        l0 c2 = A0.c(obj);
        return c2 != null && Intrinsics.areEqual(this.f16338f, c2.f16338f) && Intrinsics.areEqual(this.f16339g, c2.f16339g) && Intrinsics.areEqual(this.f16340h, c2.f16340h) && Intrinsics.areEqual(this.f16341i, c2.f16341i);
    }

    @Override // Rj.InterfaceC0847c
    public final String getName() {
        return this.f16339g;
    }

    public final int hashCode() {
        return this.f16340h.hashCode() + Rh.C.e(this.f16338f.hashCode() * 31, 31, this.f16339g);
    }

    @Override // Rj.InterfaceC0847c
    public final boolean isSuspend() {
        return false;
    }

    @Override // Uj.AbstractC0961s
    public final Vj.e j() {
        return y().j();
    }

    @Override // Uj.AbstractC0961s
    public final F l() {
        return this.f16338f;
    }

    @Override // Uj.AbstractC0961s
    public final Vj.e m() {
        y().getClass();
        return null;
    }

    @Override // Uj.AbstractC0961s
    public final boolean p() {
        return !Intrinsics.areEqual(this.f16341i, AbstractC4081c.NO_RECEIVER);
    }

    public final String toString() {
        Bk.t tVar = x0.f16403a;
        return x0.d(n());
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Lazy] */
    public final Member w() {
        if (!n().c0()) {
            return null;
        }
        C5431b c5431b = y0.f16405a;
        Hf.c b7 = y0.b(n());
        if (b7 instanceof C0957n) {
            C0957n c0957n = (C0957n) b7;
            if (c0957n.b0().h()) {
                xk.c g8 = c0957n.b0().g();
                if (!g8.j() || !g8.i()) {
                    return null;
                }
                return this.f16338f.j(c0957n.Z().getString(g8.h()), c0957n.Z().getString(g8.g()));
            }
        }
        return (Field) this.f16342j.getValue();
    }

    @Override // Uj.AbstractC0961s
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1168L n() {
        Object invoke = this.f16343k.invoke();
        Intrinsics.c(invoke, "_descriptor()");
        return (InterfaceC1168L) invoke;
    }

    public abstract h0 y();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l0(F f6, String name, String signature, Object obj) {
        this(f6, name, signature, null, obj);
        Intrinsics.d(name, "name");
        Intrinsics.d(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public l0(Uj.F r8, ak.InterfaceC1168L r9) {
        /*
            r7 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.Intrinsics.d(r9, r0)
            zk.f r0 = r9.getName()
            java.lang.String r3 = r0.b()
            java.lang.String r0 = "descriptor.name.asString()"
            kotlin.jvm.internal.Intrinsics.c(r3, r0)
            Hf.c r0 = Uj.y0.b(r9)
            java.lang.String r4 = r0.o()
            java.lang.Object r6 = kotlin.jvm.internal.AbstractC4081c.NO_RECEIVER
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Uj.l0.<init>(Uj.F, ak.L):void");
    }
}
